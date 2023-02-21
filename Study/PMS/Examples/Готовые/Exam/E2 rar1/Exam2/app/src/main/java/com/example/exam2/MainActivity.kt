package com.example.exam2

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val response1: Response = Response("404")
        val response2: Response = Response("405")
        val response3: Response = Response("404")
        val response4: Response = Response("406")



        var  responses: List<Response> = listOf(
            response1,
            response2,
            response3,
            response4
        )

        var filteredResponses = responses.filter { it.server == "404" }
        val toast = Toast.makeText(
            applicationContext,
            filteredResponses.toString(), Toast.LENGTH_SHORT
        )
        toast.show()
        Log.d("LOGGGER", filteredResponses.toString())
    }
}

interface RequestOperation{
    fun Send()
    fun Receive() = Log.d("tag", "IReceive")
}

enum class method {
    PUT, GET, POST, OPTIONS, HEAD, DELETE
}

class Request(_Host: String):RequestOperation{
    override fun Send() {
        Log.d("tag", "Send")
    }

    override fun Receive(): Int {
        Log.d("tag", "Receive")
        return 0
    }
    var Method:method = method.GET
    var ProtocolVersion: Int = 0
    var Host:String = "Host"
    var Body:String? = null

    init {
        for (char in _Host){
            if (char == '.')
            {

            }
        }

    }
    constructor(_ProtocolVersion:Int, _Host:String, _Body:String):this(_Host){
        ProtocolVersion = _ProtocolVersion
        Host = _Host
        Body = _Body
    }
}

