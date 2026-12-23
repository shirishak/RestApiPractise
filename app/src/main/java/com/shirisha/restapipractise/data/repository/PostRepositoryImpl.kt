package com.shirisha.restapipractise.data.repository

import com.shirisha.restapipractise.data.mapper.toDomain
import com.shirisha.restapipractise.data.remote.PostApiService
import com.shirisha.restapipractise.domain.model.Post
import com.shirisha.restapipractise.domain.repository.PostRepository
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val apiService: PostApiService
) : PostRepository {

    override suspend fun getPosts(): Result<List<Post>> {

        return try {

            val response = apiService.getPosts()

            if (response.isSuccessful) {

                val posts = response.body().orEmpty()
                    .map { it.toDomain() }

                Result.success(posts)

            } else {

                Result.failure(
                    Exception("API Error: ${response.code()}")
                )
            }

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
}