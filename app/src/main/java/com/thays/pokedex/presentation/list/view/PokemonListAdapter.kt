package com.thays.pokedex.presentation.list.view

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import com.thays.pokedex.R
import com.thays.pokedex.domain.model.Pokemon
import com.thays.pokedex.presentation.favorites.FavoritePokemonActivity

class PokemonListAdapter(private val onFavoriteClick: (Pokemon) -> Unit) :
    RecyclerView.Adapter<PokemonListAdapter.PokemonViewHolder>() {
    var pokemonList: List<Pokemon> = emptyList()


    class PokemonViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val textView: TextView
        val imageView: ImageView

        val imageHeart: ImageView

        init {
            textView = view.findViewById(R.id.pokemon_name) //card de pokemon que eu preciso criar
            imageView = view.findViewById(R.id.pokemon_image)// card de pokemon que eu preciso criar
            imageHeart = view.findViewById(R.id.pokemon_favorite)
        }

        val isFavorite = favoritePokemonList.contains(pokemon)

        //
//aqui entra a parte de favoritos, algo sobre o onFavoriteClick do viewModel e o imageHeart
        fun pokemonBinding(pokemon: Pokemon) {
            textView.text = pokemon.name
            imageView.load(pokemon.imageUrl) {
                if (isFavorite == true) {
                    imageHeart.load(R.drawable.ic_heart_full)
                } else {
                    imageHeart.load(R.drawable.ic_heart_border)
                }
                //   error(R.drawable.ic_error)
            }
        }


    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): PokemonViewHolder {
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.pokemon_card, viewGroup, false) //entender melhor isso aqui
        //o xml do layout de pokemon
        return PokemonViewHolder(view)//entender isso
    }

    override fun onBindViewHolder(viewHolder: PokemonViewHolder, position: Int) {
        val pokemon = pokemonList[position]

        viewHolder.pokemonBinding(pokemon)

        //colar as coisas, colar o objeto na view, cards iguais nao tem logica. so cards diferentes
//a conexao com o favorite comeca aqui
    }

    override fun getItemCount(): Int {
        return pokemonList.size
    } //saber quantos pokemons tem na lista

    // private val onFavoriteClick: ()
}
//pesquisar mais sobre o fluxo e como ele funciona
//ate pq eu nao entendi como isso funciona, por que eu preciso fazer recyclerview.adapter
//e por que o class viewholder
//falta fazer o load e o erro
//falta tb a activity