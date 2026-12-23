package com.shirisha.restapipractise.data.mapper

import com.shirisha.restapipractise.data.remote.dto.PostDto
import com.shirisha.restapipractise.domain.model.Post


fun PostDto.toDomain(): Post {
    return Post(
        id = id,
        userId = userId,
        title = title,
        body = body
    )
}