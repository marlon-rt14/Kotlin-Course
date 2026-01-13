package com.cursokotlin.SuperheroApp.ui.decoration

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import kotlin.math.ceil

class SuperheroItemDecoration(
    private val spanCount: Int, // Number of columns in the grid
    private val spacing: Int, // Spacing between items in pixels
    private val isGridMode: Boolean
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val position = parent.getChildAdapterPosition(view)
        val column = if (isGridMode) position % spanCount else 0

        // Márgenes verticales
        val isFirstRow = position < spanCount
        val totalItemCount = parent.adapter?.itemCount ?: 0
        val totalRows = ceil(totalItemCount / spanCount.toDouble()).toInt()
        val currentRow = position / spanCount
        val isLastRow = currentRow == totalRows - 1

        if (isGridMode) {
//            when (column) {
//                0 -> { // Primera columna
//                    outRect.left = spacing
//                    outRect.right = spacing / 2
//                }
//
//                spanCount - 1 -> { // Última columna
//                    outRect.left = spacing / 2
//                    outRect.right = spacing
//                }
//
//                else -> { // Columnas intermedias
//                    outRect.left = spacing / 2
//                    outRect.right = spacing / 2
//                }
//            }

//            outRect.left = spacing * (spanCount - column) / spanCount
//            outRect.right = spacing * (column + 1) / spanCount

            // Espaciado horizontal: cada ítem tiene su propio padding
            // Evitamos hacer validaciones por cada columna ya que los que se eliminan piden el margin antes de que la animacion termine
            // por eso tratamos todas las columnas tengan el espaciado intermedio. Esto hace que la primera y ultima columna tengan un espacio
            // menor. Pero lo compensamos agregando paddingHorizontal al recyclerView. De esa manera se ve simetrico siempre.
            outRect.left = spacing / 2
            outRect.right = spacing / 2

            // Espaciado vertical uniforme
//            outRect.top = if (isFirstRow) 0 else spacing / 2
//            outRect.bottom = if (isLastRow) spacing else spacing / 2
            outRect.top = 0
            outRect.bottom = spacing
        } else {
            // Modo lista: margen uniforme
            outRect.left = spacing
            outRect.right = spacing
//            outRect.top = spacing / 2
//            outRect.bottom = spacing / 2
//            outRect.top = if (isFirstRow) 0 else spacing / 2
//            outRect.bottom = if (isLastRow) spacing else spacing / 2
            outRect.top = 0
            outRect.bottom = spacing
        }
    }
}