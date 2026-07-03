package com.example.appuidesign1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.appuidesign1.databinding.ShrProductGridFragmentBinding
import com.example.appuidesign1.network.ImageRequester
import com.example.appuidesign1.network.ProductEntry
import com.google.android.material.snackbar.Snackbar

class ProductGridFragment : Fragment() {

    private var _binding: ShrProductGridFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = ShrProductGridFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up the toolbar
        (activity as? AppCompatActivity)?.setSupportActionBar(binding.appBar)

        binding.appBar.setNavigationOnClickListener(
            NavigationIconClickListener(
                requireActivity(),
                binding.productGrid,
                AccelerateDecelerateInterpolator(),
                requireContext().getDrawable(R.drawable.shr_menu),
                requireContext().getDrawable(R.drawable.shr_close_menu)
            )
        )

        // Initialize ImageRequester FIRST before adapter
        ImageRequester.init(requireContext())

        // Set up the RecyclerView
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.layoutManager = GridLayoutManager(context, 2, GridLayoutManager.VERTICAL, false)
        val adapter = ProductCardRecyclerViewAdapter(
            ProductEntry.initProductEntryList(resources)
        )
        binding.recyclerView.adapter = adapter
        
        // Add item decoration
        val largePadding = resources.getDimensionPixelSize(R.dimen.shr_product_grid_spacing)
        val smallPadding = resources.getDimensionPixelSize(R.dimen.shr_product_grid_spacing_small)
        binding.recyclerView.addItemDecoration(ProductGridItemDecoration(largePadding, smallPadding))

        // Set up the FAB (Material Component 3)
        binding.fab.setOnClickListener {
            Snackbar.make(view, "Item added to cart", Snackbar.LENGTH_SHORT)
                .setAction("Undo") { /* Logika undo */ }
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
