package com.thays.pokedex.presentation.favorites

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.thays.pokedex.R
import com.thays.pokedex.presentation.themes.PokedexTheme
import com.thays.pokedex.presentation.themes.brown
import com.thays.pokedex.presentation.themes.heartRed
import androidx.compose.foundation.lazy.items
import com.thays.pokedex.domain.model.Pokemon


class FavoritePokemonActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            val fakePokemons = listOf(
                Pokemon(
                    1,
                    "pikachu",
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/25.png"
                ),
                Pokemon(
                    2,
                    "Bulbasaur",
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png"
                ),
                Pokemon(
                    3,
                    "Charmander",
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/4.png"
                ),
                Pokemon(
                    4,
                    "pikachu",
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/25.png"
                ),
                Pokemon(
                    5,
                    "Bulbasaur",
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png"
                ),
                Pokemon(
                    6,
                    "Charmander",
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/4.png"
                )

            )
            PokedexTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column() {
                        FavoritePokemonLayout(
                            modifier = Modifier,
                            onBackClick = { finish() })
                        PokemonFavoriteList(
                            pokemons = fakePokemons
                        )
                    }
                }
            }
        }
    }
}


//fazer o compose da tela, so coloca uma tela vazia de favoritos por enquanto
@Composable
fun FavoritePokemonLayout(modifier: Modifier = Modifier, onBackClick: () -> Unit) {
    Box(Modifier.fillMaxWidth()
        .padding(top = 100.dp)
        .then(modifier)) {
            Text(
                text = "Pokedex",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.Center)
            )

            Row(modifier = Modifier.align(Alignment.CenterEnd)
                .padding(end = 5.dp),
                verticalAlignment = Alignment.CenterVertically) {

                FavoriteTopBar(onBackClick)
                Icon(
                    painter = painterResource(R.drawable.ic_heart_full),
                    contentDescription = "Favorite Heart ",
                    tint = heartRed
                )
            }
        }
    }


@Composable
fun FavoriteTopBar(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(onClick = onBackClick) {
        Icon(
            painter = painterResource(R.drawable.ic_go_back),
            contentDescription = "Go back arrow",
            tint = brown

        )
    }
}

@Composable
fun PokemonFavoriteList(pokemons: List<Pokemon>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(pokemons, key = { it.id }) { pokemon ->
            PokemonCard(
                pokemonName = pokemon.name,
                pokemonImageUrl = pokemon.imageUrl,
                isSaved = true,
                onSaveClick = {}
            )
        }

    }

}

@Preview(showBackground = true)
@Composable
fun FavoritePokemonLayoutPreview() {
    PokedexTheme {
        val fakePokemons = listOf(
            Pokemon(
                1,
                "pikachu",
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/25.png"
            ),
            Pokemon(
                2,
                "Bulbasaur",
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png"
            ),
            Pokemon(
                3,
                "Charmander",
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/4.png"
            ),
            Pokemon(
                4,
                "pikachu",
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/25.png"
            ),
            Pokemon(
                5,
                "Bulbasaur",
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/1.png"
            ),
            Pokemon(
                6,
                "Charmander",
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/4.png"
            )
        )
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column() {
                FavoritePokemonLayout(
                    modifier = Modifier
                        .padding(76.dp),
                    onBackClick = {}
                )
                PokemonFavoriteList(
                    pokemons = fakePokemons
                )
            }
        }
    }
}


//coisas para fazer dps, o coracao esta menor, eu queria que eles ficassem mais
//o canto tb, entao eu tenho que pesquisar isso dps
//como fazer o espaco aumentar, qual o bug que faz aumentar o padding diminuir
//o coracao e eu quero o coracao mais perto do canto.
// ve se tira o compose da tela e joga a logica disso para outro lugar
//precisa juntar as duas telas, use lazyColumn
//consertar o jeito que organizei pokedex e coracao