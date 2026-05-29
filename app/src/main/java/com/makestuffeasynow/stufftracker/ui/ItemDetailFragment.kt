package com.makestuffeasynow.stufftracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.data.Item
import com.makestuffeasynow.stufftracker.databinding.FragmentItemDetailBinding
import com.makestuffeasynow.stufftracker.viewmodel.ItemViewModel
import java.text.SimpleDateFormat
import java.util.*

class ItemDetailFragment : Fragment() {
    private var _binding: FragmentItemDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemViewModel by viewModels()
    private val args: ItemDetailFragmentArgs by navArgs()
    private var currentItem: Item? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentItemDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }

        viewModel.getItemById(args.itemId).observe(viewLifecycleOwner) { item ->
            item?.let {
                currentItem = it
                bindItem(it)
            }
        }

        binding.btnEdit.setOnClickListener {
            val action = ItemDetailFragmentDirections.actionItemDetailFragmentToEditItemFragment(args.itemId)
            findNavController().navigate(action)
        }

        binding.btnDelete.setOnClickListener {
            showDeleteDialog()
        }

        binding.btnFavourite.setOnClickListener {
            toggleFavourite()
        }
    }

    private fun bindItem(item: Item) {
        binding.tvDetailName.text = item.name
        binding.detailCategoryChip.text = item.category
        
        binding.rowLocation.tvRowLabel.text = getString(R.string.label_location)
        binding.rowLocation.tvRowValue.text = item.location
        binding.rowLocation.ivRowIcon.setImageResource(R.drawable.ic_items)

        binding.rowCategory.tvRowLabel.text = getString(R.string.label_category)
        binding.rowCategory.tvRowValue.text = item.category
        binding.rowCategory.ivRowIcon.setImageResource(R.drawable.ic_items)

        binding.rowNote.tvRowLabel.text = getString(R.string.label_note)
        binding.rowNote.tvRowValue.text = if (item.note.isEmpty()) "No notes added" else item.note
        binding.rowNote.ivRowIcon.setImageResource(R.drawable.ic_items)

        binding.rowDate.tvRowLabel.text = "Added on"
        binding.rowDate.tvRowValue.text = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(item.createdAt))
        binding.rowDate.ivRowIcon.setImageResource(R.drawable.ic_history)

        if (item.isFavourite) {
            binding.btnFavourite.text = getString(R.string.btn_favourited)
            binding.btnFavourite.setIconResource(R.drawable.ic_favorite_filled)
        } else {
            binding.btnFavourite.text = getString(R.string.btn_favourite)
            binding.btnFavourite.setIconResource(R.drawable.ic_favorite)
        }
    }

    private fun toggleFavourite() {
        currentItem?.let { item ->
            val updatedItem = item.copy(isFavourite = !item.isFavourite, updatedAt = System.currentTimeMillis())
            viewModel.update(updatedItem)
            val msg = if (updatedItem.isFavourite) getString(R.string.msg_added_fav) else getString(R.string.msg_removed_fav)
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDeleteDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Delete this item?")
            .setMessage("This cannot be undone.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Delete") { _, _ ->
                currentItem?.let {
                    viewModel.delete(it)
                    Toast.makeText(requireContext(), R.string.msg_deleted, Toast.LENGTH_SHORT).show()
                    findNavController().popBackStack()
                }
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
