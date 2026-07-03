package com.example.appuidesign1.network

import android.content.Context
import android.graphics.Bitmap
import android.util.DisplayMetrics
import android.util.LruCache
import com.android.volley.RequestQueue
import com.android.volley.toolbox.ImageLoader
import com.android.volley.toolbox.Volley

/**
 * ImageRequester that uses Volley to fetch images and store them in an LruCache.
 */
object ImageRequester {
    private var requestQueue: RequestQueue? = null
    lateinit var imageLoader: ImageLoader
        private set

    /**
     * Sets up the ImageRequester with the context.
     */
    fun init(context: Context) {
        val displayMetrics = context.resources.displayMetrics
        val screenHeight = displayMetrics.heightPixels
        val screenWidth = displayMetrics.widthPixels
        val screenBytes = screenWidth * screenHeight * 4
        val maxByteSize = screenBytes * 3

        requestQueue = Volley.newRequestQueue(context)
        imageLoader = ImageLoader(requestQueue, object : ImageLoader.ImageCache {
            private val lruCache = object : LruCache<String, Bitmap>(maxByteSize) {
                override fun sizeOf(url: String, bitmap: Bitmap): Int {
                    return bitmap.byteCount
                }
            }

            override fun getBitmap(url: String): Bitmap? {
                return lruCache.get(url)
            }

            override fun putBitmap(url: String, bitmap: Bitmap) {
                lruCache.put(url, bitmap)
            }
        })
    }
}
