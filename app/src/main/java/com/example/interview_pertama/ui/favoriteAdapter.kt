package com.example.interview_pertama.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.interview_pertama.R
import com.example.interview_pertama.databinding.ItemQuoteBinding
import com.example.interview_pertama.local.entity.Quote
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FavoriteAdapter(
    private val onDeleteClick: (Quote) -> Unit
) : RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder>() {

    private var favorites: List<Quote> = emptyList()
    private val dateFormat = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())

    fun submitList(list: List<Quote>) {
        favorites = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val binding = ItemQuoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FavoriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        holder.bind(favorites[position])
    }

    override fun getItemCount(): Int = favorites.size

    inner class FavoriteViewHolder(
        private val binding: ItemQuoteBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(quote: Quote) {
            binding.body.text = quote.quoteBody
            binding.author.text = binding.root.context.getString(
                R.string.author_format,
                quote.nameAuthor
            )
            val savedMillis = quote.timeStamp.toLongOrNull()
            binding.savedDate.text = if (savedMillis != null) {
                binding.root.context.getString(
                    R.string.saved_format,
                    dateFormat.format(Date(savedMillis))
                )
            } else {
                binding.root.context.getString(R.string.saved_format, quote.timeStamp)
            }
            binding.deleteButton.setOnClickListener {
                onDeleteClick(quote)
            }
        }
    }
}
