package com.example.modul9recycleviewnewsapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class NewsAdapter(private val newsList: List<News>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val VIEW_TYPE_HIGHLIGHT = 1
        const val VIEW_TYPE_LIST = 2
    }

    inner class HighlightViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_highlight_title)
        val image: ImageView = itemView.findViewById(R.id.iv_highlight_image)
    }

    inner class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_list_title)
        val image: ImageView = itemView.findViewById(R.id.iv_list_image)
    }

    override fun getItemViewType(position: Int): Int {
        return newsList[position].viewType
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_HIGHLIGHT) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.highlight_item, parent, false)
            HighlightViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.list_item, parent, false)
            ListViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val currentNews = newsList[position]

        if (holder.itemViewType == VIEW_TYPE_HIGHLIGHT) {
            val highlightHolder = holder as HighlightViewHolder
            highlightHolder.title.text = currentNews.title
            Glide.with(highlightHolder.itemView.context)
                .load(currentNews.image) // Diperbarui untuk menangani Any (URL/Drawable)
                .into(highlightHolder.image)
        } else {
            val listHolder = holder as ListViewHolder
            listHolder.title.text = currentNews.title
            Glide.with(listHolder.itemView.context)
                .load(currentNews.image) // Diperbarui untuk menangani Any (URL/Drawable)
                .into(listHolder.image)
        }
    }

    override fun getItemCount() = newsList.size
}
