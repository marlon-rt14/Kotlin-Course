package com.cursokotlin.SuperheroApp.ui.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.cursokotlin.SuperheroApp.data.SuperheroItemResponse
import com.cursokotlin.databinding.ItemSuerpheroListBinding
import com.squareup.picasso.Picasso

//import com.squareup.picasso3.Picasso

class SuperheroViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemSuerpheroListBinding.bind(view)

    fun bind(superhero: SuperheroItemResponse) {
        binding.tvSuperheroName.text = superhero.name
        Picasso.get()
            .load("https://picsum.photos/200")
//            .load(superhero.image.url)
            .into(binding.ivSuperheroImage)
    }
}

//        val picasso = Picasso.Builder(binding.ivSuperheroImage.context).loggingEnabled(true).indicatorsEnabled(true).build()
//        picasso.load(superhero.image.url).into(binding.ivSuperheroImage)