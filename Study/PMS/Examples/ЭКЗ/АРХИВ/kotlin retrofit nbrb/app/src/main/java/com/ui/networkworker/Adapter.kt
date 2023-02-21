package com.ui.networkworker

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
//Для вывода
class Adapter(private val context: Context) :
    RecyclerView.Adapter<Adapter.PostViewHolder>() {

    private val posts = ArrayList<Post>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item, parent, false) as View
        return PostViewHolder(view)
    }

    fun setData(list: List<Post>) {
        posts.clear()
        posts.addAll(list)
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]

        holder.itemContainer.setOnClickListener {
            val intent = Intent(context, PostActivity::class.java)

            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            intent.putExtra("Cur_ID", post.cur_id)

            context.startActivity(intent)
        }

        if (post.title.length > 35) {
            post.title = post.title.removeRange(35, post.title.length) + "..."
        }

        if (post.body!!.length > 35) {
            post.body = post.body.removeRange(35, post.body.length) + "..."
        }

        holder.headerTextView.text = post.title
        holder.contentTextView.text = post.body
    }

    override fun getItemCount() = posts.size

    inner class PostViewHolder : RecyclerView.ViewHolder {
        val headerTextView: TextView
        val contentTextView: TextView
        val itemContainer: LinearLayout

        constructor(view: View) : super(view) {
            headerTextView = view.findViewById(R.id.headerTextView)
            contentTextView = view.findViewById(R.id.contentTextView)
            itemContainer = view.findViewById(R.id.item_container)
        }
    }
}
