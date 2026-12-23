package com.shirisha.restapipractise.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shirisha.restapipractise.domain.usecase.GetPostsUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PostUiState())
    val uiState: StateFlow<PostUiState> = _uiState.asStateFlow()

    init {
        fetchPosts()
    }

    fun fetchPosts() {

        viewModelScope.launch {

            _uiState.value = PostUiState(isLoading = true)

            getPostsUseCase().fold(

                onSuccess = { posts ->
                    _uiState.value = PostUiState(
                        isLoading = false,
                        posts = posts
                    )
                },

                onFailure = { exception ->
                    _uiState.value = PostUiState(
                        isLoading = false,
                        error = exception.message ?: "Something went wrong"
                    )
                }
            )
        }
    }
}