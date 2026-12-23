package com.shirisha.restapipractise.presentation

import com.shirisha.restapipractise.domain.model.Post


data class PostUiState(
    val isLoading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val error: String? = null
)