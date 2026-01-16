package com.example.trivialapp_base

sealed class Routes(val route: String) {
    object PantallaMenu:Routes("Menu")
    object PantallaTrivial:Routes("Trivial")
    object PantallaResults:Routes("Results")
}