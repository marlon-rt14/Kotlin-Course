package com.cursokotlin.SuperheroApp.ui.activity

import android.graphics.PorterDuff
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cursokotlin.R
import com.cursokotlin.SuperheroApp.ui.adapter.SuperheroAdapter2
import com.cursokotlin.SuperheroApp.ViewMode
import com.cursokotlin.SuperheroApp.data.SuperheroDataResponse
import com.cursokotlin.SuperheroApp.network.ApiService
import com.cursokotlin.SuperheroApp.ui.decoration.SuperheroItemDecoration
import com.cursokotlin.databinding.ActivitySuperheroListBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class SuperheroListActivity : AppCompatActivity() {
    //
//    private lateinit var searchView: SearchView
    private lateinit var retrofit: Retrofit
//    private lateinit var progressBar: ProgressBar

    private lateinit var binding: ActivitySuperheroListBinding

    //    private lateinit var adapter: SuperheroAdapter
    private lateinit var adapter: SuperheroAdapter2

    private lateinit var listLayoutManager: LinearLayoutManager
    private lateinit var gridLayoutManager: GridLayoutManager

    private lateinit var listDecoration: SuperheroItemDecoration
    private lateinit var gridDecoration: SuperheroItemDecoration


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySuperheroListBinding.inflate(layoutInflater)
//        setContentView(R.layout.activity_superhero_list)
        setContentView(binding.root)
        getRetrofit()
        initUI()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
//            val bottomInset = insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom
//            view.setPadding(
//                view.paddingLeft,
//                view.paddingTop,
//                view.paddingRight,
//                bottomInset
//            )
//            insets
//        }

        // Iniciar la busqueda
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    searchByName(query)
                }
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean = false

        })

        binding.ivListView.setOnClickListener { onListViewClicked() }
        binding.ivCardView.setOnClickListener { onCardViewClicked() }
    }

    private fun onListViewClicked() {
        binding.rvSuperheroes.layoutManager = listLayoutManager
//        binding.rvSuperheroes.removeItemDecoration(gridDecoration)
//        binding.rvSuperheroes.addItemDecoration(listDecoration)
        switchItemDecoration(listDecoration)
        adapter.setViewMode(ViewMode.LIST)
        highlightSelectedView(binding.ivListView, binding.ivCardView)
    }

    private fun onCardViewClicked() {
        binding.rvSuperheroes.layoutManager = gridLayoutManager
//        binding.rvSuperheroes.removeItemDecoration(listDecoration)
//        binding.rvSuperheroes.addItemDecoration(gridDecoration)
        switchItemDecoration(gridDecoration)
        adapter.setViewMode(ViewMode.GRID)
        highlightSelectedView(binding.ivCardView, binding.ivListView)
    }

    private fun switchItemDecoration(newDecoration: RecyclerView.ItemDecoration) {
        while (binding.rvSuperheroes.itemDecorationCount > 0) {
            binding.rvSuperheroes.removeItemDecorationAt(0)
        }
        binding.rvSuperheroes.addItemDecoration(newDecoration)
    }

    private fun searchByName(query: String) {
        binding.progressBar.isVisible = true
        lifecycleScope.launch(Dispatchers.IO) {
            val response: Response<SuperheroDataResponse> =
                retrofit.create(ApiService::class.java).getSuperheroes(query)

            withContext(Dispatchers.Main) {
                binding.progressBar.isVisible = false
                if (response.isSuccessful) {
                    val data = response.body()?.results ?: emptyList()
                    // TODO: mostrar resultados en la UI
//                    adapter.updateList(data)
                    adapter.submitList(data.toList())

                } else {
                    Toast.makeText(
                        this@SuperheroListActivity,
                        "Ha ocurrido un error",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun getRetrofit() {
        retrofit = Retrofit
            .Builder()
            .baseUrl("https://superheroapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private fun highlightSelectedView(selected: ImageView, other: ImageView) {
        val activeColor = ContextCompat.getColor(this, R.color.dark_blue)
        val inactiveColor = ContextCompat.getColor(this, R.color.gray_dark)

        selected.setColorFilter(activeColor, PorterDuff.Mode.SRC_IN)
        other.setColorFilter(inactiveColor, PorterDuff.Mode.SRC_IN)
    }

    fun initUI() {
        highlightSelectedView(binding.ivListView, binding.ivCardView)
        val spacing = resources.getDimensionPixelSize(R.dimen.grid_spacing)
        listDecoration = SuperheroItemDecoration(1, spacing, false)
        gridDecoration = SuperheroItemDecoration(3, spacing, true)
        binding.rvSuperheroes.removeItemDecoration(gridDecoration)
        binding.rvSuperheroes.addItemDecoration(listDecoration)

        // Con binding evitamos hacer findViewById para acceder a las vistas
//        searchView = findViewById(R.id.searchView)
//        progressBar = findViewById(R.id.progressBar)
        adapter = SuperheroAdapter2()
        binding.rvSuperheroes.setHasFixedSize(true) // Le estás diciendo al RecyclerView que su tamaño no cambiará aunque el contenido sí lo haga. Esto mejora el rendimiento porque evita cálculos innecesarios de redimensionamiento.
        // Aquí defines cómo se colocan los superhéroes en la vitrina:
        // * LinearLayoutManager los organiza uno debajo del otro, como una lista vertical.
        // * También podrías usar GridLayoutManager si quisieras una cuadrícula, por ejemplo.
        listLayoutManager = LinearLayoutManager(this)
        gridLayoutManager = GridLayoutManager(this, 3) // 2 columnas
        binding.rvSuperheroes.layoutManager = listLayoutManager
        binding.rvSuperheroes.adapter = adapter
        binding.rvSuperheroes.itemAnimator = DefaultItemAnimator().apply {
            addDuration = 300
            removeDuration = 300
            moveDuration = 300
            changeDuration = 300
        }
    }
}