package com.pol.testkotlin

class Request constructor(
        _method: String,
        _host: String,
        _body: String
):IRequestOperation {
    var method: String
    var protocolVersion: Int? = null
    var host: String
    var body: String

    init {
        this.method = _method
        if(_host.contains(".",ignoreCase = true)){
            this.host = _host
        }else
            this.host = _host + "."
        this.body = _body
    }
//дергаем метод send в конструкторе,в базовый конструктор передаем метод хост и бади
    constructor(_method: String,_protocolVersion: Int?,_host: String,_body: String) : this(_method,_host,_body){
        this.send(_method,_protocolVersion,_host,_body)
    }

    override fun send(method: String, protocolVersion: Int?, host: String, body: String) {
        this.body = body
        this.host = host
        this.method = method
        this.protocolVersion = protocolVersion
    }
    companion object{
        fun  Request.Ex(): Boolean{
            var isCheckCV = true
            if(this.protocolVersion!= null){
                isCheckCV = false
            }
            return isCheckCV
        }
    }
}