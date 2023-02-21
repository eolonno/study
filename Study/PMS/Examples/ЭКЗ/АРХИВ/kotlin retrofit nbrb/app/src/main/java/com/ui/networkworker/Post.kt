package com.ui.networkworker

import com.google.gson.annotations.SerializedName
//класс ответа - то,что получааем, объявляем поля для данных и указываем с какими именами они будут находиться в джсоне
data class Post( @SerializedName("Cur_ID") var cur_id: Int,
                 @SerializedName("Cur_Code") var cur_code: Int,
                @SerializedName("Cur_Abbreviation") var title: String,
                @SerializedName("Cur_Name") var body: String)