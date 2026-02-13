package com.example.fitpro.ui.profile

sealed class ProfileUiEvent {
    object NavigateToOrders : ProfileUiEvent()
    object NavigateToEditProfile : ProfileUiEvent()
    object NavigateToSettings : ProfileUiEvent()
    object NavigateToHelp : ProfileUiEvent()
}

