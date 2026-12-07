package com.thays.pokedex

import com.thays.pokedex.ToggleFavoriteUseCaseTestMock.pokemon
import com.thays.pokedex.ToggleFavoriteUseCaseTestMock.pokemon_second
import com.thays.pokedex.domain.usecase.ToggleFavoriteUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class ToggleFavoriteUseCaseUnitTest {
    private val useCase = ToggleFavoriteUseCase()

    @Test
    fun `toggling on a null list adds the pokemon`() {
        val result = useCase(null, pokemon)

        assertEquals(listOf(pokemon), result)
    }

    @Test
    fun `toggling on an empty list adds the pokemon`() {
        val result = useCase(emptyList(), pokemon)
        assertEquals(listOf(pokemon), result)
    }

    @Test
    fun `toggling removes a favorite pokemon`() {
        val pokemons = listOf(pokemon, pokemon_second)
        val remove = pokemon
        val result = useCase(pokemons, remove)

        assertEquals(listOf(pokemon_second), result)
    }

    @Test
    fun `toggling adds a new pokemon`() {
        val pokemons = listOf(pokemon)
        val add = pokemon_second
        val result = useCase(pokemons, add)

        assertEquals(listOf(pokemon, pokemon_second), result)
    }

    @Test
    fun `toggling imutability`() {
        val currentList = listOf(pokemon)
        val result = useCase(currentList, pokemon_second)

        assertEquals(listOf(pokemon, pokemon_second), result)
        assertEquals(listOf(pokemon), currentList)

    }

    @Test
    fun `toggling a pokemon that doesnt exist`() {
        val currentList = listOf(pokemon)
        val pokemonNotInList = pokemon_second
        val result = currentList.filterNot { it == pokemonNotInList }

        assertEquals(listOf(pokemon), result)
    }

}
//testar - nao da pane se tiver nulo, nao da pane se tiver vazio, se a lsita esta retornando com os pokemons vazios
//conseguir remover um pokemon dos favoritos
//comeca com o mais simples(nulo ou vazio)
//montar o teste se a lista estiver vazia nao pode quebrar nada
//passar no teste
//teste e codigo
//teste se a lsita estiver nula nao pode quebrar nada
//agora faz o codigo
//teste da lista completa
//se o teste esta certo, e para mudar o codigo, nao mudar o teste para rodar no codigo
//esse teste e aonde vai receber a lista de favoritos
//evita ao maximo colocar contexto
//contexto pede biblioteca android e nao queremos isso
// estamos testando logica
//classe kotlin so
//dps de tudo, se quiser, adriano vai ensinar a fazer teste instrumental automatico.
//perguntar para android por que precisa importar e se nao pode ser sem importar