package com.pol.testkotlin

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.pol.testkotlin.Request.Companion.Ex

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val get1 = Request("GET",1,"google","hello from google")
        val get2 = Request("POST",1,"yandex","hello from yandex")
        val get3 = Request("POST",1,"joom","hello from joom")
        val get4 = Request("POST",4,"amigo","hello from amigo")
        val get5 = Request("POST","BELSTU","hello from BSTU")
        val get6 = Request("DELETE",1,"mail","hello from mail")
        Toast.makeText(this, "CV is null: ${get5.Ex()}", Toast.LENGTH_SHORT).show()

        val list = mutableListOf<Request>(get1,get2,get3,get4,get5,get6)
        for (request in list){
            if(request.method =="POST"){
                Toast.makeText(this, "${request.receive(request.method,request.protocolVersion,request.host,request.body)}", Toast.LENGTH_SHORT).show()
            }
        }

    }
}