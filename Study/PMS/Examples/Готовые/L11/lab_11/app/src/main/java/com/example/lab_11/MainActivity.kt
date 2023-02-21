package com.example.lab_11

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import java.util.*
import kotlin.collections.LinkedHashSet


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        //2 c
        if(string is String){
            Log.d("tag", string)
        }
        if(integer is Int){
            Log.d("tag", "$integer - int")
        }

        //2 e
        val num_or_str:Int? = null
        Log.d("tag", num_or_str.toString())

        //3 a
        Log.d("tag",sum(5.3, 5.6, 7.1).toString())

        //3 b
        Log.d("tag", isValid("login@mail.com","1234567").toString())

        //3 c
        var HolyDay = Holidays.Christmas
        HolyDay.isHoliday()
        var Day = Holidays.Day2
        Day.isHoliday()

        //3 d
        Log.d("tag", doOperation(5,4,'/').toString())

        //3 e
        val numarr = intArrayOf(1,4,2,53,78,2,94,34,21)
        numarr.indexOfMax(numarr)

        //3 f
        Log.d("tag", "hell".coincidence("helm").toString())

        //4 a
        Log.d("tag", factorial(5).toString())
        Log.d("tag", factorial2(5).toString())

        //5 b
        nums+=10
        nums+=11
        nums+=12

        //только уникальные
        var set:Set<Int> = LinkedHashSet(nums)

        //только нечетные
        nums = nums.filter { it % 2 != 0 }

        //сслыка на функцию
        nums = nums.filter(::isPrime)

        for(i in set)
            Log.d("tag", i.toString())

        nums.find { it == 2 }
        nums.groupBy { it }
        nums.all { it > 10 }
        nums.any{ it < 20}

        //Деструктиризация
        val menuData = listOf("soup","harcho","45")
        val (type, price, _) = menuData
        Log.d("tag", "$type , $price")

        /*val menuData2 = listOf("soup","harcho","45")
        val (type2, name2, price2) = menuData2
        Log.d("tag", "$type2 , $name2, $price2")*/

        //5 c
        map_marks.mapValues {
            when {
                it.value == 40 -> it.value.minus(30)
                it.value == 39 -> it.value.minus(30)
                it.value == 38 -> it.value.minus(30)
                it.value in 35..37 -> {//it.value = 7
                    }
                it.value in 32..34 -> {}
                it.value in 29..31 -> {}
                it.value in 25..28 -> {}
                it.value in 22..24 -> {}
                it.value in 19..21 -> {}
                it.value in 0..18 -> {}
                else -> Log.d("tag", "404")
            }
        }
    }

    //2 a
    val num:Int = 5
    val str:String = "hey, buddy"
    val doub:Double = 5.4

    var num2 = 6
    var str2 = "hey, dear buddy"
    var doub2 = 6.5

    //2 b
    var byte:Byte = 1
    var integer:Int = byte.toInt()
    private val string:String = integer.toString()

    //поместив переменные или методы в companion object
    //можно обращаться к ним через имя содержащего класса
    //без явного указания имени объекта
    companion object {
        //2 d
        const val max_time:Int = 30
    }

    //3 a
    fun sum (vararg values: Double): Double{
        var sum:Double = 0.0
        for(n in values){
            sum+=n
        }
        return sum
    }

    //3 b
    fun isValid(login:String, password:String): Boolean {
        val notNull:() -> Boolean = {login.isNotEmpty() && password.isNotEmpty()}
        return (notNull() && android.util.Patterns.EMAIL_ADDRESS.matcher(login).matches()
                && password.trim().length >= 6
                && password.trim().length <= 12)
       }

    //3 c
    enum class Holidays(val date:String){
        Christmas("25.12"),
        NewYear("31.12"),
        IndependentDay("03.07"),
        Day("02.02"),
        Day2("03.02");

        fun isHoliday(){
            if(date.isEmpty() || date.length!=5){
                throw Exception()
            }
            else{
                when(date){
                    Christmas.date -> Log.d("tag", Christmas.name)
                    NewYear.date -> Log.d("tag", NewYear.name)
                    IndependentDay.date -> Log.d("tag", IndependentDay.name)
                    else -> Log.d("tag", "It's not a holiday")
                }
            }
        }
    }

    //3 d
    fun doOperation(a:Int, b:Int, operation:Char):Double{
        when(operation){
            '+' -> return a.toDouble()+b.toDouble()
            '-' -> return a.toDouble()-b.toDouble()
            '*' -> return a.toDouble()*b.toDouble()
            '/' -> return a.toDouble()/b.toDouble()
            else -> return 0.0
        }
    }

    //4 a
    fun factorial(n: Int):Double{
        var result = 1
        var n2 = n
        while(n2 > 1){
            result *= n2
            n2--
        }
        return result.toDouble()
    }

    fun factorial2(n: Int):Double = if(n < 2) 1.0 else n * factorial2(n -1)


    //4 b
    fun isPrime(n: Int):Boolean{
        val n_sqrt = Math.sqrt(n.toDouble())
        for(i in 2..n_sqrt.toInt()){
            if(n % i != 0){
                return true
            }
        }
        return false
    }

    //5 a
    fun containsIn(collections: Collection<Int>):Boolean = collections.any{collections.contains(this.integer)}

    //5 b
    var nums = listOf(1,2,3,4,5,6,6,7,8,9,0)

    //5c
    var map_marks = mapOf("Popov" to 35, "Gena" to 24, "Vasya" to 15)

}

//3 e
fun IntArray.indexOfMax(a: IntArray):Int?{
    val num = a.max()
    var count = 0
    for(i in a){
        if(i == num){
            Log.d("tag","index : $count")
            break
        }
        count++
    }
    return count
}

//3 f
fun String.coincidence(s:String):Int?{
    var i = 0
    var count = 0
    for(ss in s){
        if(this.get(i) == ss){
            count++
        }
        i++
    }
    return count
}

