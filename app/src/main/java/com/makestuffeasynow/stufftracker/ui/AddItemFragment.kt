package com.makestuffeasynow.stufftracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.data.Item
import com.makestuffeasynow.stufftracker.databinding.FragmentAddItemBinding
import com.makestuffeasynow.stufftracker.viewmodel.ItemViewModel

class AddItemFragment : Fragment() {
    private var _binding: FragmentAddItemBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupCategorySpinner()

        binding.toolbar.setNavigationOnClickListener { findNavController().popBackStack() }

        binding.btnSave.setOnClickListener {
            saveItem()
        }
    }

    private fun setupCategorySpinner() {
        val categories = resources.getStringArray(R.array.categories)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
        binding.spinnerCategory.setAdapter(adapter)
    }

    private fun saveItem() {
        val name = binding.etName.text.toString().trim()
        val location = binding.etLocation.text.toString().trim()
        val category = binding.spinnerCategory.text.toString()
        val note = binding.etNote.text.toString().trim()

        if (name.isEmpty() || location.isEmpty()) {
            if (name.isEmpty()) shakeView(binding.layoutName)
            if (location.isEmpty()) shakeView(binding.layoutLocation)
            Toast.makeText(requireContext(), R.string.msg_fill_fields, Toast.LENGTH_SHORT).show()
            return
        }

        val item = Item(
            name = name,
            location = location,
            category = if (category.isEmpty()) "Other" else category,
            note = note
        )

        viewModel.insert(item)
        Toast.makeText(requireContext(), R.string.msg_saved, Toast.LENGTH_SHORT).show()
        findNavController().popBackStack()
    }

    private fun shakeView(view: View) {
        val shake = AnimationUtils.loadAnimation(requireContext(), android.R.anim.fade_in) // Placeholder for real shake
        view.startAnimation(shake)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
