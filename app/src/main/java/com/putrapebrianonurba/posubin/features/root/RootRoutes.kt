package com.putrapebrianonurba.posubin.features.root

sealed class RootRoutes(val route: String) {
    data object Authentication : RootRoutes("authentication_graph")
    data object Administration : RootRoutes("administration_graph")
    data object Owner : RootRoutes("owner_graph")
    data object Marketing : RootRoutes("marketing_graph")
    data object Production : RootRoutes("production_graph")
}