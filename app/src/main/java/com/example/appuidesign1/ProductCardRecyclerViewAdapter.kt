package com.example.appuidesign1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.ImageLoader
import com.example.appuidesign1.network.ImageRequester
import com.example.appuidesign1.network.ProductEntry

/**
 * Adapter used to show a simple grid of products.
 */
class ProductCardRecyclerViewAdapter(private val productList: List<ProductEntry>) : RecyclerView.Adapter<ProductCardViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductCardViewHolder {
        val layoutView = LayoutInflater.from(parent.context).inflate(R.layout.shr_main_grid_card, parent, false)
        return ProductCardViewHolder(layoutView)
    }

    override fun onBindViewHolder(holder: ProductCardViewHolder, position: Int) {
        if (position < productList.size) {
            val product = productList[position]
            holder.productTitle.text = product.title
            holder.productPrice.text = product.price
            
            // Menggunakan NetworkImageView secara otomatis (Lebih stabil)
            holder.productImage.setDefaultImageResId(R.drawable.product_image_placeholder)
            holder.productImage.setErrorImageResId(android.R.drawable.ic_dialog_alert)
            holder.productImage.setImageUrl(product.url, ImageRequester.imageLoader)
        }
    }

    override fun getItemCount(): Int {
        return productList.size
    }
}
