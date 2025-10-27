package com.example.fixit.presentation.screens.task_edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fixit.data.di.IoDispatcher
import com.example.fixit.domain.usecases.TaskUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskEditViewModel @Inject constructor(
    private val taskUseCases: TaskUseCases,
    savedStateHandle: SavedStateHandle,
    @IoDispatcher private val dispatcher: CoroutineDispatcher
) : ViewModel() {

    private val _state = MutableStateFlow(TaskEditState())
    val state: StateFlow<TaskEditState> = _state

    private val errorHandler = CoroutineExceptionHandler { _, e ->
        e.printStackTrace()
        _state.value = _state.value.copy(
            error = e.message,
            isLoading = false
        )
    }

    private var currentTaskId: Int? = null

    init {
        savedStateHandle.get<Int>("taskId")?.let { id ->
            if (id != -1) {
                viewModelScope.launch(dispatcher + errorHandler) {
                    taskUseCases.getTaskByID(id)?.also { task ->
                        currentTaskId = id
                        _state.value = _state.value.copy(
                            taskItem = task,
                            isLoading = false,
                            isTitleHintVisible = task.title.isBlank(),
                            isDescriptionHintVisible = task.description.isBlank()
                        )
                    }
                }
            } else {
                _state.value = _state.value.copy(
                    isLoading = false
                )
            }
        }
    }

    sealed class UiEvent {
        data object Save : UiEvent()
        data object Back : UiEvent()
    }

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    fun onEvent(event: TaskEditEvent) {
        when (event) {
            is TaskEditEvent.EnteredTitle -> {
                _state.value = _state.value.copy(
                    taskItem = _state.value.taskItem.copy(
                        title = event.value
                    )
                )
            }


            is TaskEditEvent.EnteredDescription -> {
                _state.value = _state.value.copy(
                    taskItem = _state.value.taskItem.copy(
                        description = event.value
                    )
                )
            }


            is TaskEditEvent.ChangeTitleFocus -> {
                val shouldTitleHintBeVisible =
                    !event.focusState.isFocused && _state.value.taskItem.title.isBlank()
                _state.value = _state.value.copy(
                    isTitleHintVisible = shouldTitleHintBeVisible
                )
            }


            is TaskEditEvent.ChangeDescriptionFocus -> {
                val shouldDescriptionHintBeVisible =
                    !event.focusState.isFocused && _state.value.taskItem.title.isBlank()
                _state.value = _state.value.copy(
                    isDescriptionHintVisible = shouldDescriptionHintBeVisible
                )
            }


            is TaskEditEvent.SaveTask -> {
                viewModelScope.launch(dispatcher + errorHandler) {


                    if (currentTaskId != null) {
                        taskUseCases.updateTask(_state.value.taskItem)
                    } else {
                        taskUseCases.addTask(
                            _state.value.taskItem.copy(
                                id = null
                            )
                        )
                    }
                    _eventFlow.emit(UiEvent.Save)
                }
            }


            is TaskEditEvent.Delete -> {
                viewModelScope.launch(dispatcher + errorHandler) {
                    if (currentTaskId != null) {
                        taskUseCases.deleteTask(_state.value.taskItem)
                    }
                    _eventFlow.emit(UiEvent.Back)
                }
            }


            is TaskEditEvent.Back -> {
                viewModelScope.launch(dispatcher + errorHandler) {
                    _eventFlow.emit(UiEvent.Back)
                }
            }
        }
    }
}