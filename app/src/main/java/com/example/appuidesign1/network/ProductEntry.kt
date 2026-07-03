package com.example.appuidesign1.network

import android.content.res.Resources
import com.example.appuidesign1.R
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.BufferedReader
import java.util.ArrayList

/**
 * A product entry in the list of products.
 */
data class ProductEntry(
    val title: String,
    val dynamicUrl: String,
    val url: String,
    val price: String,
    val description: String
) {
    companion object {
        fun initProductEntryList(resources: Resources): List<ProductEntry> {
            return getMockProducts()
        }

        private fun getMockProducts(): List<ProductEntry> {
            // Updated to use stable placeholder images since GitHub URLs are 404
            return listOf(
                ProductEntry("Vagabond sack", "", "https://picsum.photos/id/1/600/600", "$120", "High quality canvas sack with leather details."),
                ProductEntry("Stella sunglasses", "", "https://picsum.photos/id/10/600/600", "$58", "Modern and stylish sunglasses for everyday use."),
                ProductEntry("Whitney belt", "", "https://picsum.photos/id/11/600/600", "$35", "Durable leather belt."),
                ProductEntry("Garden strand", "", "https://picsum.photos/id/12/600/600", "$98", "Elegant garden strand for your home."),
                ProductEntry("Strut earrings", "", "https://picsum.photos/id/13/600/600", "$20", "Stylish earrings to match any outfit."),
                ProductEntry("Varsity socks", "", "https://picsum.photos/id/14/600/600", "$12", "Comfortable varsity socks.")
            )
        }
    }
}
