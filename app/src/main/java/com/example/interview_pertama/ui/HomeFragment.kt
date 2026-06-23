package com.example.interview_pertama.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.interview_pertama.R
import com.example.interview_pertama.databinding.FragmentHomeBinding
import com.example.interview_pertama.local.entity.Quote
import com.example.interview_pertama.network.NetworkResult
import com.example.interview_pertama.network.response.GetQuoteResponse
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModel()
    private val favoriteViewmodel: FavoriteViewModel by viewModel()

    private var currentQuote: GetQuoteResponse? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.quote.observe(viewLifecycleOwner) { data ->
            when (data) {
                is NetworkResult.Success -> showSuccess(data.data)
                is NetworkResult.Error -> showError(data.error ?: "Unknown error")
                is NetworkResult.Loading -> showLoading()
            }
        }

        favoriteViewmodel.insertResult.observe(viewLifecycleOwner) { result ->
            when (result) {
                true -> Toast.makeText(requireContext(), R.string.favorite_added, Toast.LENGTH_SHORT).show()
                false -> Toast.makeText(requireContext(), R.string.favorite_already_exists, Toast.LENGTH_SHORT).show()
                null -> { }
            }
        }

        binding.refreshButton.setOnClickListener {
            viewModel.loadQuote()
        }

        binding.favoriteButton.setOnClickListener {
            val quoteData = currentQuote?.quote ?: return@setOnClickListener
            val quote = Quote(
                quoteBody = quoteData.body.orEmpty(),
                nameAuthor = quoteData.author.orEmpty(),
                timeStamp = System.currentTimeMillis().toString()
            )
            favoriteViewmodel.insertFavorite(quote)
        }

        binding.favoriteNavButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_favoriteFragment)
        }

        binding.demoLoadingButton.setOnClickListener { viewModel.demoLoading() }
        binding.demoErrorButton.setOnClickListener { viewModel.demoError() }
        binding.demoNormalButton.setOnClickListener { viewModel.demoNormal() }
    }

    private fun showLoading() {
        binding.indeterminateBar.visibility = View.VISIBLE
        binding.body.visibility = View.GONE
        binding.author.visibility = View.GONE
        binding.errorText.visibility = View.GONE
        binding.refreshButton.isEnabled = false
        binding.favoriteButton.isEnabled = false
    }

    private fun showSuccess(data: GetQuoteResponse) {
        currentQuote = data
        binding.indeterminateBar.visibility = View.GONE
        binding.body.visibility = View.VISIBLE
        binding.author.visibility = View.VISIBLE
        binding.errorText.visibility = View.GONE
        binding.refreshButton.isEnabled = true
        binding.favoriteButton.isEnabled = true

        val body = data.quote?.body.orEmpty()
        binding.body.text = if (body.isNotEmpty()) "\"$body\"" else ""
        binding.author.text = getString(
            R.string.author_format,
            data.quote?.author.orEmpty()
        )
    }

    private fun showError(message: String) {
        binding.indeterminateBar.visibility = View.GONE
        binding.body.visibility = View.GONE
        binding.author.visibility = View.GONE
        binding.errorText.visibility = View.VISIBLE
        binding.errorText.text = getString(R.string.error_loading_quote, message)
        binding.refreshButton.isEnabled = true
        binding.favoriteButton.isEnabled = false
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
