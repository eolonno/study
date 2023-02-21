package com.ui.networkworker

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    private lateinit var uiDispatch: CoroutineDispatcher
    private lateinit var job: Job
    private lateinit var viewAdapter: Adapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        viewAdapter = Adapter(this)
        post_list.layoutManager = LinearLayoutManager(this)
        post_list.adapter = viewAdapter
        getPosts()
    }

    private fun getPosts() {
        uiDispatch = Dispatchers.Main
        job = Job()
        GlobalScope.launch(Dispatchers.Main + job) {
            progressBar.visibility = View.VISIBLE
            delay(1500)
            fetchPosts()
        }
    }

    private suspend fun fetchPosts() {
        val endpoint = Api.getInstace()
        val response = endpoint.getPostsAsync().await()

        if (response.isSuccessful) {
            response.body()?.let {
                viewAdapter.setData(it.toList())
            }
        }
        progressBar.visibility = View.GONE
    }

    override fun onDestroy() {
        super.onDestroy()
        if (!job.isCancelled) {
            job.cancel()
        }
    }
}

