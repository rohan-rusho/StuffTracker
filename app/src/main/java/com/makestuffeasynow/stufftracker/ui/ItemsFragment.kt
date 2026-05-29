package com.makestuffeasynow.stufftracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.databinding.FragmentItemsBinding
import com.makestuffeasynow.stufftracker.viewmodel.ItemViewModel

class ItemsFragment : Fragment() {
    private var _binding: FragmentItemsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemViewModel by viewModels()
    private lateinit var adapter: ItemAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentItemsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearch()
        setupObservers()

        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_addItemFragment)
        }

        binding.btnSearch.setOnClickListener {
            binding.searchView.visibility = View.VISIBLE
            binding.btnSearch.visibility = View.GONE
            binding.searchView.isIconified = false
        }
    }

    private fun setupRecyclerView() {
        adapter = ItemAdapter(
            onItemClick = { item ->
                val action = MainFragmentDirections.actionMainFragmentToItemDetailFragment(item.id)
                findNavController().navigate(action)
            },
            onFavClick = { item ->
                val updatedItem = item.copy(isFavourite = !item.isFavourite, updatedAt = System.currentTimeMillis())
                viewModel.update(updatedItem)
                val msg = if (updatedItem.isFavourite) getString(R.string.msg_added_fav) else getString(R.string.msg_removed_fav)
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        )
        binding.rvItems.layoutManager = LinearLayoutManager(requireContext())
        binding.rvItems.adapter = adapter
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setSearchQuery(newText ?: "")
                return true
            }
        })

        binding.searchView.setOnCloseListener {
            binding.searchView.visibility = View.GONE
            binding.btnSearch.visibility = View.VISIBLE
            viewModel.setSearchQuery("")
            false
        }
    }

    private fun setupObservers() {
        viewModel.allItems.observe(viewLifecycleOwner) { items ->
            if (viewModel.searchedItems.value == null || binding.searchView.visibility == View.GONE) {
                updateList(items)
            }
        }

        viewModel.searchedItems.observe(viewLifecycleOwner) { items ->
            if (binding.searchView.visibility == View.VISIBLE) {
                updateList(items)
            }
        }
    }

    private fun updateList(items: List<com.makestuffeasynow.stufftracker.data.Item>) {
        adapter.submitList(items)
        binding.emptyState.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
