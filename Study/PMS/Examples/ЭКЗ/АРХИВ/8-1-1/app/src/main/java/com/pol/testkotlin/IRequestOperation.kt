package com.pol.testkotlin

interface IRequestOperation {

    fun send(method: String, protocolVersion: Int?, host: String, body: String)
    fun receive(method: String, protocolVersion: Int?, host: String, body: String): String {
        var response=""
        if(protocolVersion!=null){
           response ="Method: ${method} \n" +
                    "PV: ${protocolVersion} \n" +
                    "Host: ${host} \n" +
                    "Body: ${body}"
        }
        else{
            response ="Method: ${method} \n" +
                    "PV: ${protocolVersion} \n" +
                    "Host: ${host} \n" +
                    "Body: ${body}"
        }
        return response
    }
}