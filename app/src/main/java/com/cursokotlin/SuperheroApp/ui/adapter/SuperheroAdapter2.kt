package com.cursokotlin.SuperheroApp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.cursokotlin.R
import com.cursokotlin.SuperheroApp.ViewMode
import com.cursokotlin.SuperheroApp.data.SuperheroItemResponse

class SuperheroAdapter2(private var viewMode: ViewMode = ViewMode.LIST) :
    ListAdapter<SuperheroItemResponse, SuperheroViewHolder>(
        SuperheroDiffCallback()
    ) {

    //    fun setViewMode(viewMode: ViewMode) {
//        this.viewMode = viewMode
//        notifyDataSetChanged()
//    }

    // Esto le dice al adapter: “todos los ítems deben cambiar de tipo de vista,
    // pero no necesito redibujar desde cero”.
    fun setViewMode(viewMode: ViewMode) {
        if (this.viewMode != viewMode) {
            this.viewMode = viewMode
            notifyItemRangeChanged(0, itemCount)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (viewMode) {
            ViewMode.LIST -> 0
            ViewMode.GRID -> 1
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SuperheroViewHolder {
        val layout = when (viewType) {
            0 -> R.layout.item_suerphero_list
            1 -> R.layout.item_superhero_card
            else -> throw IllegalArgumentException("Invalid View Type")
        }
        val view = LayoutInflater
            .from(parent.context)
            .inflate(layout, parent, false)
        return SuperheroViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: SuperheroViewHolder,
        position: Int
    ) {
        return holder.bind(getItem(position))
    }
}