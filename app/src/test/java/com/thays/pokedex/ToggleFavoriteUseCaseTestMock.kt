package com.thays.pokedex

import com.thays.pokedex.domain.model.Pokemon
import com.thays.pokedex.domain.usecase.ToggleFavoriteUseCase
import org.junit.Test

object ToggleFavoriteUseCaseTestMock {
      val useCase = ToggleFavoriteUseCase()
     val pokemon = Pokemon(
        1,
        "Bulbasaur",
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png"
    )
     val pokemon_second = Pokemon(
        id = 2,
        name = "Charmander",
        imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/5.png"
    )

}