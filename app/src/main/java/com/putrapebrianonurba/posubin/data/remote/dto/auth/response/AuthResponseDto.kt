package com.putrapebrianonurba.posubin.data.remote.dto.auth.response

data class AuthResponseDto(
    val token: String,
    val user: UserDto
)