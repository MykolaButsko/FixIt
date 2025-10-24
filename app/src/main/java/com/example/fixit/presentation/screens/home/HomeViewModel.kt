package com.example.fixit.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fixit.domain.usecases.TaskUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val taskUseCases: TaskUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(TaskState())
    val state: StateFlow<TaskState> = _state

    init {
        getTasks()
    }

    private fun getTasks() {
        viewModelScope.launch {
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
                viewModelScope.launch {
                    taskUseCases.toggleCompleteTask(task = event.taskItem)
                    getTasks()
                }
            }
        }
    }
}