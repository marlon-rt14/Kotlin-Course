package com.cursokotlin.SuperheroApp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.cursokotlin.R
import com.cursokotlin.SuperheroApp.data.SuperheroItemResponse

class SuperheroAdapter(var superheroList: List<SuperheroItemResponse> = emptyList()) :
    RecyclerView.Adapter<SuperheroViewHolder>() {

    fun updateList(newList: List<SuperheroItemResponse>) {
        superheroList = newList
        notifyDataSetChanged() // Esto le dice al adapter: “¡Oye! Tengo nuevos superhéroes, actualízate”.
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SuperheroViewHolder {
        return SuperheroViewHolder(
            LayoutInflater
                .from(parent.context)
                .inflate(R.layout.item_suerphero_list, parent, false)
        )
    }

    override fun onBindViewHolder(
        holder: SuperheroViewHolder,
        position: Int
    ) = holder.bind(superheroList[position])

    override fun getItemCount(): Int = superheroList.size
}