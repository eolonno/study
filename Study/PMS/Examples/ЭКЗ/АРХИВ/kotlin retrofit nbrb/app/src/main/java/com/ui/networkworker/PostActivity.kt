package com.ui.networkworker

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import kotlinx.android.synthetic.main.activity_post.*
import kotlinx.coroutines.*

class PostActivity : AppCompatActivity() {

    private lateinit var uiDispatch: CoroutineDispatcher
    private lateinit var job: Job

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post)
        val id = intent.getIntExtra("Cur_ID", 0)
        getPost(id)
    }


    fun getPost(id: Int) {
        uiDispatch = Dispatchers.Main
        job = Job()

        GlobalScope.launch(Dispatchers.Main + job) {
            progressBarPost.visibility = View.VISIBLE
            val post = fetchPost(id)
            headerEditText.setText(post.title)
            contentEditText.setText(post.body)
            progressBarPost.visibility = View.GONE
        }
    }
    override fun onDestroy() {
        super.onDestroy()
        if (!job.isCancelled) {
            job.cancel()
        }
    }
}
//отправляем асинхронный запрос на эндпоинт, потом если запрос успешен через let получаем объект пост
suspend fun fetchPost(id: Int): Post {
    val endpoint = Api.getInstace()
    val response = endpoint.getPostAsync(id).await()
    if (response.isSuccessful) {
        response.body()?.let {
            return it
        }
    }
    return Post(0, 0, "", "")
}