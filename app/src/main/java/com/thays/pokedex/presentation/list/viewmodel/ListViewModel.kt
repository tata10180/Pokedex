package com.thays.pokedex.presentation.list.viewmodel


import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thays.pokedex.domain.model.Pokemon
import com.thays.pokedex.domain.repository.ListRepository
import com.thays.pokedex.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.launch
import java.io.IOException

sealed class PokemonUiState {
    object Loading : PokemonUiState()
    data class Success(val pokemons: List<Pokemon>) : PokemonUiState()
    data class Error(val message: String) : PokemonUiState()
}

class ListViewModel(private val repository: ListRepository, private val toggleFavoriteUseCase: ToggleFavoriteUseCase) : ViewModel() {

    private val _uiState = MutableLiveData<PokemonUiState>()
    private val _favoritePokemonList = MutableLiveData<List<Pokemon>>(emptyList())
    val favoritePokemonList: LiveData<List<Pokemon>> = _favoritePokemonList
    val uiState: LiveData<PokemonUiState> = _uiState

    init{loadPokemon(100, 0)}

    fun loadPokemon(limit: Int, offset: Int) {
        viewModelScope.launch {
            _uiState.value = PokemonUiState.Loading
            try {
                val pokemons = repository.getPokemonList(limit, offset)
                _uiState.value = PokemonUiState.Success(pokemons)
            } catch (e: Exception) {
                Log.e("ListViewModel", "Falha ao carregar", e)
                _uiState.value = PokemonUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    fun onFavoriteClick(pokemon: Pokemon){
        val updatedList = toggleFavoriteUseCase(_favoritePokemonList.value, pokemon)
        _favoritePokemonList.value = updatedList
    }

}


//tirar mutable pokemon
//precisa colocar algo no getPokemon tp name ou limit,offset
//service nao e usado
//o resultado ainda nao atualiza o estado
//quem chama getPokemon
// val pokemon = mutablePokemons.asStateFlow()