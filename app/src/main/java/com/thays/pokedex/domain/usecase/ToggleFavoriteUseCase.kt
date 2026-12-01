package com.thays.pokedex.domain.usecase

import com.thays.pokedex.domain.model.Pokemon

class ToggleFavoriteUseCase {
    operator fun invoke(currentList: List<Pokemon>?, pokemon: Pokemon): List<Pokemon> {
//        if (currentList == null) {
//            return listOf(pokemon)
//        } else {
//            return (currentList ?: emptyList()) + pokemon
//        }
//
//        if (currentList.isNullOrEmpty()) {
//            return listOf(pokemon)
//        } else {
//            return currentList.orEmpty() + pokemon
//        }

        if (currentList.orEmpty().contains(pokemon)) {
            return currentList.orEmpty().filterNot {
                it == pokemon
            }
        } else {
            return currentList.orEmpty() + pokemon
        }

    } //lista pode vir vazia, null ou com algo. se estiver null transforma em vazia para nao quebrar
    //adiciona se tiver vazio, e remove se tiver algo dentro
}


//use case para favoritar e add no favorite screen e desfavoritar e sumir