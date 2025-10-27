package com.example.fixit.presentation.screens.task_edit

import androidx.compose.ui.focus.FocusState

sealed class TaskEditEvent {
    data class EnteredTitle(val value: String) : TaskEditEvent()
    data class EnteredDescription(val value: String) : TaskEditEvent()

    data class ChangeTitleFocus(val focusState: FocusState): TaskEditEvent()
    data class ChangeDescriptionFocus(val focusState: FocusState): TaskEditEvent()

    data object SaveTask : TaskEditEvent()
    data object Delete: TaskEditEvent()
    data object Back: TaskEditEvent()
}