package com.tecnasa.mytecnasaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class ProductAdapter(private val products: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgviewProduct: ImageView = view.findViewById(R.id.imgviewProduct)
        val txtviewProductName: TextView = view.findViewById(R.id.txtviewProductName)
        val txtviewProductPrice: TextView = view.findViewById(R.id.txtviewProductPrice)
        val txtviewProductQuantity: TextView = view.findViewById(R.id.txtviewProductQuantity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.imgviewProduct.setImageResource(product.img)
        holder.txtviewProductName.text = product.name
        holder.txtviewProductPrice.text = String.format(Locale.getDefault(), "USD $%.2f", product.price)
        holder.txtviewProductQuantity.text = String.format(Locale.getDefault(), "Cantidad: %d", product.quantity)
    }

    override fun getItemCount(): Int = products.size
}
