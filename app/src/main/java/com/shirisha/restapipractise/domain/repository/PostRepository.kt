package com.shirisha.restapipractise.domain.repository

import com.shirisha.restapipractise.domain.model.Post



interface PostRepository {

    suspend fun getPosts(): Result<List<Post>>
}