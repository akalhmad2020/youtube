package com.ahmed.youtubevideosearch

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ahmed.youtubevideosearch.databinding.ItemVideoBinding
import com.ahmed.youtubevideosearch.model.VideoItem
import com.bumptech.glide.Glide

class VideoAdapter(
    private val items: List<VideoItem>
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    inner class VideoViewHolder(val binding: ItemVideoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val binding = ItemVideoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VideoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val item = items[position]
        val snippet = item.snippet

        holder.binding.tvTitle.text = snippet.title ?: "No title"
        holder.binding.tvDescription.text = snippet.description ?: "No description"
        holder.binding.tvChannel.text = "Channel: ${snippet.channelTitle ?: "Unknown"}"
        holder.binding.tvPublishedAt.text = "Published: ${snippet.publishedAt ?: "N/A"}"

        val imageUrl = snippet.thumbnails?.high?.url
            ?: snippet.thumbnails?.medium?.url
            ?: snippet.thumbnails?.default?.url

        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .placeholder(android.R.drawable.ic_menu_report_image)
            .into(holder.binding.imgThumbnail)
    }

    override fun getItemCount(): Int = items.size
}
