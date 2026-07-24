package com.putrapebrianonurba.posubin.core.utils.common

import com.putrapebrianonurba.posubin.features.root.RootRoutes

fun roleRouteMapper(role: String): String {
    return when (role) {
        "Pemilik" -> RootRoutes.Owner.route
        "Manajer Administrasi" -> RootRoutes.Administration.route
        "Manajer Produksi" -> RootRoutes.Production.route
        "Manajer Pemasaran" -> RootRoutes.Marketing.route
        else -> RootRoutes.Authentication.route
    }
}