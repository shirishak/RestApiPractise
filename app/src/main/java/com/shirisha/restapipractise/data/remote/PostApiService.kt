package com.shirisha.restapipractise.data.remote

import com.shirisha.restapipractise.data.remote.dto.PostDto
import retrofit2.Response
import retrofit2.http.GET

interface PostApiService {

    @GET("posts")
    suspend fun getPosts(): Response<List<PostDto>>
}