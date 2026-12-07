package com.thays.pokedex

import androidx.compose.ui.geometry.Offset
import com.thays.pokedex.domain.model.Pokemon
import com.thays.pokedex.domain.repository.ListRepository
import com.thays.pokedex.domain.usecase.ToggleFavoriteUseCase
import junit.framework.TestCase.assertEquals
import org.junit.Before
import org.junit.Test

class FakeListRepository(
    private val initialPokemons: List<Pokemon>
) : ListRepository {
     override suspend fun getPokemonList(limit: Int, offset: Int): List<Pokemon> {
        return initialPokemons
    }

    override suspend fun getPokemonFromDetails(name: String): Pokemon {
        return initialPokemons.first{it.name == name}
    }
}

class ListViewModelTest() {
    private lateinit var repository: ListRepository
    private lateinit var useCase: ToggleFavoriteUseCase

    @Before
    fun setUp() {
        val fakePokemons = listOf(
            Pokemon(id = 1L, name = "Bulbasaur", imageUrl = null),
            Pokemon(id = 2L, name = "Charmander, imageUrl = null)
                    repository = FakeListRepository(fakePokemons)
                    useCase = ToggleFavoriteUseCase()

    }

    @Test
    fun `toggling a pokemon marks it as favorite`() {

        val bulbasaur = Pokemon(id = 1L, name = "Bulbasaur", imageUrl = null)

        val initialFavorites = emptyList<Pokemon>()

        val updatedFavorites = useCase(initialFavorites, bulbasaur)

        assertEquals(listOf(bulbasaur), updatedFavorites)
    }
}
