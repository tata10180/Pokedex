package com.thays.pokedex.presentation.list.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.thays.pokedex.domain.repository.ListRepository
import com.thays.pokedex.domain.usecase.ToggleFavoriteUseCase

class ListViewModelFactory(private val repository: ListRepository, private val toggleFavoriteUseCase: ToggleFavoriteUseCase) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ListViewModel(repository, toggleFavoriteUseCase) as T
    }
}