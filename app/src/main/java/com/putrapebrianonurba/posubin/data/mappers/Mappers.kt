package com.putrapebrianonurba.posubin.data.mappers

import com.putrapebrianonurba.posubin.data.remote.dto.ResponseDto
import com.putrapebrianonurba.posubin.domain.model.Response

fun ResponseDto.toDomain(): Response {
    return Response(
        message = message
    )
}
