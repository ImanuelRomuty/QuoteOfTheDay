package com.example.interview_pertama.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.interview_pertama.databinding.FragmentFavoriteBinding
import com.example.interview_pertama.local.entity.Quote
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoriteFragment : Fragment() {

    private var _binding: FragmentFavoriteBinding? = null
    private val viewModel: FavoriteViewModel by viewModel()
    private val binding get() = _binding!!

    private lateinit var adapter: FavoriteAdapter
    private var latestFavorites: List<Quote> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        renderUi()
    }

    private fun renderUi() {
        adapter = FavoriteAdapter { quote ->
            viewModel.deleteFavorite(quote)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FavoriteFragment.adapter
        }

        viewModel.getFavorites().observe(viewLifecycleOwner) { favorites ->
            latestFavorites = favorites.orEmpty()
            updateContent()
        }

        viewModel.demoState.observe(viewLifecycleOwner) {
            updateContent()
        }

        binding.demoLoadingButton.setOnClickListener { viewModel.demoLoading() }
        binding.demoErrorButton.setOnClickListener { viewModel.demoError() }
        binding.demoNormalButton.setOnClickListener { viewModel.demoNormal() }
    }

    private fun updateContent() {
        when (viewModel.demoState.value) {
            FavoriteViewModel.DemoState.LOADING -> {
                binding.loadingBar.visibility = View.VISIBLE
                binding.errorText.visibility = View.GONE
                binding.recyclerView.visibility = View.GONE
                binding.emptyText.visibility = View.GONE
            }
            FavoriteViewModel.DemoState.ERROR -> {
                binding.loadingBar.visibility = View.GONE
                binding.errorText.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
                binding.emptyText.visibility = View.GONE
            }
            null -> {
                binding.loadingBar.visibility = View.GONE
                binding.errorText.visibility = View.GONE
                val isEmpty = latestFavorites.isEmpty()
                binding.emptyText.visibility = if (isEmpty) View.VISIBLE else View.GONE
                binding.recyclerView.visibility = if (isEmpty) View.GONE else View.VISIBLE
                adapter.submitList(latestFavorites)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
