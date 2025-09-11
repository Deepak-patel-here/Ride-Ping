package com.deepakjetpackcompose.rideping.ui.naviagtion

import kotlinx.serialization.Serializable

sealed class Routes {
    @Serializable
    object OnBoarding : Routes()            //this is the onboarding screen route

    @Serializable
    object Login : Routes()                  //this is the login screen route

    @Serializable
    object Signup : Routes()                   //this is the signup screen route

    @Serializable
    object Home:Routes()
}