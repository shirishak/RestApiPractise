package com.shirisha.restapipractise.domain.usecase

import com.shirisha.restapipractise.domain.model.Post
import com.shirisha.restapipractise.domain.repository.PostRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val repository: PostRepository
) {

    suspend operator fun invoke(): Result<List<Post>> {
        return repository.getPosts()
    }
}