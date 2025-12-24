package com.example.fixit.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fixit.data.di.IoDispatcher
import com.example.fixit.domain.usecases.TaskUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val taskUseCases: TaskUseCases,
    @IoDispatcher private val dispatcher: CoroutineDispatcher
) : ViewModel() {

    private val _state = MutableStateFlow(TaskState())
    val state: StateFlow<TaskState> = _state

    private val errorHandler = CoroutineExceptionHandler { _, e ->
        e.printStackTrace()
        _state.value = _state.value.copy(
            error = e.message,
            isLoading = false
        )
    }

    init {
        getTasks()
    }

    private fun getTasks() {
        viewModelScope.launch(dispatcher + errorHandler) {
            taskUseCases.getTasks().collectLatest { tasks ->
                _state.value = _state.value.copy(
                    tasks = tasks,
                    isLoading = false
                )
            }
        }
    }

    fun onEvent(event: TaskEvent) {
        when (event) {
            is TaskEvent.Complete -> {
                viewModelScope.launch(dispatcher + errorHandler) {
                    taskUseCases.toggleCompleteTask(task = event.taskItem)
                    getTasks()
                }
            }
        }
    }
}