package com.example.mysocialapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.mysocialapp.databinding.ItemPostBinding // Import View Binding

class PostAdapter(
    private val context: Context,
    private val listener: OnPostActionListener
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private var postList: List<Post> = emptyList()


    interface OnPostActionListener {
        fun onEditClick(post: Post)
        fun onDeleteClick(post: Post)
    }


    inner class PostViewHolder(val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {

        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun getItemCount(): Int = postList.size

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]


        holder.binding.apply {
            textViewUsername.text = post.username
            textViewCaption.text = post.caption


            Glide.with(context)
                .load(post.profileImageUrl)
                .placeholder(R.drawable.ic_profile_placeholder)
                .error(R.drawable.ic_profile_placeholder)
                .into(imageViewProfile)


            if (post.postImageUrl != null && post.postImageUrl!!.isNotEmpty()) {
                imageViewPost.visibility = View.VISIBLE
                Glide.with(context)
                    .load(post.postImageUrl)
                    .placeholder(R.drawable.ic_image_placeholder)
                    .error(R.drawable.ic_image_error)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .into(imageViewPost)
            } else {
                imageViewPost.visibility = View.GONE
            }


            imageViewOptions.setOnClickListener {
                showPopupMenu(it, post)
            }
        }
    }

    private fun showPopupMenu(view: View, post: Post) {
        val popup = PopupMenu(context, view)
        popup.menuInflater.inflate(R.menu.post_options_menu, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_edit -> {
                    listener.onEditClick(post)
                    true
                }
                R.id.action_delete -> {
                    listener.onDeleteClick(post)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }


    fun submitList(newList: List<Post>) {
        postList = newList
        notifyDataSetChanged()
    }
}