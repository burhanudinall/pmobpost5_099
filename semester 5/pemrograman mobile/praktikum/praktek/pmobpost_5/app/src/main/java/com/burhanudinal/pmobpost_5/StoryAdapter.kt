package com.example.mysocialapp

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mysocialapp.databinding.ItemStoryBinding

class StoryAdapter(
    private val context: Context
) : RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    private var storyList: List<Story> = emptyList()


    inner class StoryViewHolder(val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val binding = ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding)
    }

    override fun getItemCount(): Int = storyList.size

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val story = storyList[position]

        holder.binding.apply {
            textViewStoryUsername.text = story.username


            Glide.with(context)
                .load(story.profileImageUrl)
                .placeholder(R.drawable.ic_profile_placeholder)
                .error(R.drawable.ic_profile_placeholder)
                .into(imageViewStoryProfile)
        }


    }


    fun submitList(newList: List<Story>) {
        storyList = newList
        notifyDataSetChanged()
    }
}