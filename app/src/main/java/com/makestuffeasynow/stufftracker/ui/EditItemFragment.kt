package com.makestuffeasynow.stufftracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.data.Item
import com.makestuffeasynow.stufftracker.databinding.FragmentAddItemBinding
import com.makestuffeasynow.stufftracker.viewmodel.ItemViewModel

class EditItemFragment : Fragment() {
    private var _binding: FragmentAddItemBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemViewModel by viewModels()
    private val args:
            EditItemFragmentArgs by navArgs()
    private var currentItem: Item? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.title = getString(R.string.title_edit_item)
        binding.btnSave.text = getString(R.string.btn_update)

        setupCategorySpinner()

        viewModel.getItemById(args.itemId).observe(viewLifecycleOwner) { item ->
            item?.let {
                currentItem = it
                prefillData(it)
            }
        }

        binding.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }

        binding.btnSave.setOnClickListener {
            updateItem()
        }
    }

    private fun setupCategorySpinner() {
        val categories = resources.getStringArray(R.array.categories)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
        binding.spinnerCategory.setAdapter(adapter)
    }

    private fun prefillData(item: Item) {
        binding.etName.setText(item.name)
        binding.etLocation.setText(item.location)
        binding.spinnerCategory.setText(item.category, false)
        binding.etNote.setText(item.note)
    }

    private fun updateItem() {
        val name = binding.etName.text.toString().trim()
        val location = binding.etLocation.text.toString().trim()
        val category = binding.spinnerCategory.text.toString()
        val note = binding.etNote.text.toString().trim()

        if (name.isEmpty() || location.isEmpty()) {
            Toast.makeText(requireContext(), R.string.msg_fill_fields, Toast.LENGTH_SHORT).show()
            return
        }

        currentItem?.let {
            val updatedItem = it.copy(
                name = name,
                location = location,
                category = category,
                note = note,
                updatedAt = System.currentTimeMillis()
            )
            viewModel.update(updatedItem)
            Toast.makeText(requireContext(), R.string.msg_updated, Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
