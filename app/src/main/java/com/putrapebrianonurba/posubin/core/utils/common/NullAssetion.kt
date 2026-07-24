package com.putrapebrianonurba.posubin.core.utils.common

fun String?.orEmpty() = this ?: ""
fun Int?.orEmpty() = this ?: 0
fun List<String?>.orEmpty() = this ?: emptyList()