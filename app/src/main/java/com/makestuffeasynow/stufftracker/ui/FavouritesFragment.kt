package com.makestuffeasynow.stufftracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.databinding.FragmentFavouritesBinding
import com.makestuffeasynow.stufftracker.viewmodel.ItemViewModel

class FavouritesFragment : Fragment() {
    private var _binding: FragmentFavouritesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemViewModel by viewModels()
    private lateinit var adapter: ItemAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFavouritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ItemAdapter(
            onItemClick = { item ->
                val action = MainFragmentDirections.actionMainFragmentToItemDetailFragment(item.id)
                findNavController().navigate(action)
            },
            onFavClick = { item ->
                val updatedItem = item.copy(isFavourite = false, updatedAt = System.currentTimeMillis())
                viewModel.update(updatedItem)
                Toast.makeText(requireContext(), R.string.msg_removed_fav, Toast.LENGTH_SHORT).show()
            }
        )

        binding.rvFavourites.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFavourites.adapter = adapter

        viewModel.favouriteItems.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.tvEmptyFavourites.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
