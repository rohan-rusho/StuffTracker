package com.makestuffeasynow.stufftracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.makestuffeasynow.stufftracker.R
import com.makestuffeasynow.stufftracker.databinding.FragmentSettingsBinding
import com.makestuffeasynow.stufftracker.viewmodel.ItemViewModel

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ItemViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupCategories()

        binding.btnAbout.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("About StuffTracker")
                .setMessage("A simple app to keep track of your stuff. Built with modern Android practices.")
                .setPositiveButton("Close", null)
                .show()
        }

        binding.btnClearAll.setOnClickListener {
            showClearAllDialog()
        }

        binding.btnClearHistory.setOnClickListener {
            Toast.makeText(requireContext(), R.string.msg_clear_history, Toast.LENGTH_SHORT).show()
        }

        binding.btnAddDummyData.setOnClickListener {
            viewModel.addDummyData()
            Toast.makeText(requireContext(), "20 Dummy items added!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupCategories() {
        val categories = resources.getStringArray(R.array.categories)
        categories.forEach { category ->
            val chip = Chip(requireContext())
            chip.text = category
            binding.chipGroupCategories.addView(chip)
        }
    }

    private fun showClearAllDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Clear All Items?")
            .setMessage("This will permanently delete ALL your saved items and favourites. This action cannot be undone.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Yes, Delete All") { _, _ ->
                viewModel.deleteAll()
                Toast.makeText(requireContext(), R.string.msg_clear_all, Toast.LENGTH_SHORT).show()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
