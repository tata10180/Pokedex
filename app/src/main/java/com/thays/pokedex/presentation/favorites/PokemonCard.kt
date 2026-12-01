package com.thays.pokedex.presentation.favorites

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.thays.pokedex.R
import com.thays.pokedex.domain.model.Pokemon
import com.thays.pokedex.presentation.themes.PokedexTheme
import com.thays.pokedex.presentation.themes.brown
import com.thays.pokedex.presentation.themes.heartRed
import com.thays.pokedex.presentation.themes.light_bluegray
import com.thays.pokedex.presentation.themes.light_greyBlue


@Composable
fun PokemonCard(
    pokemonName: String,
    pokemonImageUrl: String?,
    isSaved: Boolean,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
        .fillMaxWidth(),
        RoundedCornerShape(25.dp),
        colors = CardDefaults.cardColors(light_greyBlue),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {

        Box(modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .padding(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = pokemonName,
                    modifier = Modifier
                        .padding(start = 10.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = brown
                )

                IconButton(onClick = onSaveClick) {
                    Icon(
                        painter = painterResource(
                            if (isSaved) R.drawable.ic_heart_full
                            else R.drawable.ic_heart_border
                        ),
                        contentDescription = "Favorite Heart",
                        tint = heartRed
                    )
                }
            }

            AsyncImage(
                model = pokemonImageUrl,
                contentDescription = "Pokemon Image",
                modifier = Modifier
                    .size(120.dp)
                .align(Alignment.BottomEnd),//talvez tirar
                error = painterResource(R.drawable.ic_error),
                fallback = painterResource(R.drawable.ic_error)

                //terminar isso
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonCardPreview() {
    PokedexTheme {
        PokemonCard(
            pokemonName = "Mamoswine",
            pokemonImageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/473.png",
            isSaved = true,
            onSaveClick = {},
            modifier = Modifier
        )
    }
}