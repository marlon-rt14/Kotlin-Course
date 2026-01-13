package com.cursokotlin.SuperheroApp.ui.adapter

import androidx.recyclerview.widget.DiffUtil
import com.cursokotlin.SuperheroApp.data.SuperheroItemResponse

class SuperheroDiffCallback : DiffUtil.ItemCallback<SuperheroItemResponse>() {
    override fun areItemsTheSame(
        oldItem: SuperheroItemResponse,
        newItem: SuperheroItemResponse
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: SuperheroItemResponse,
        newItem: SuperheroItemResponse
    ): Boolean {
        return oldItem == newItem
    }
}