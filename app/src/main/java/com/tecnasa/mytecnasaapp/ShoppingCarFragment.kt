package com.tecnasa.mytecnasaapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * A simple [Fragment] subclass.
 */
class ShoppingCarFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_shopping_car, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Obtener el RecyclerView desde el layout
        val recyclerViewShoppingCarList = view.findViewById<RecyclerView>(R.id.recyclerviewShoppingCarList)

        // Configurar el LayoutManager
        recyclerViewShoppingCarList.layoutManager = LinearLayoutManager(requireContext())

        // Crear datos de prueba (Usando el icono por defecto como ejemplo)
        val productList = listOf(
            Product(R.mipmap.ic_launcher, "Laptop Dell", 1200.0, 1),
            Product(R.mipmap.ic_launcher, "Mouse Inalámbrico", 25.0, 2),
            Product(R.mipmap.ic_launcher, "Monitor 27\"", 300.0, 1),
            Product(R.mipmap.ic_launcher, "Teclado Mecánico", 85.0, 1)
        )

        // Configurar el Adapter
        val adapter = ProductAdapter(productList)
        recyclerViewShoppingCarList.adapter = adapter
    }

    companion object {
        @JvmStatic
        fun newInstance() = ShoppingCarFragment()
    }
}
