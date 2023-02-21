package com.example.lab_12

import android.graphics.Point
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var horse = FigureOnTheDesk("Horse","White","A",2)
        horse.RunToPosition("A", 4)

        var horseCondition = FigureOnTheDesk.Condition()
        horseCondition.inBattle = "No"
        horseCondition.canBump = "Yes"
        horseCondition.canGo = "Yes"

        horse.deleteFigure()


        var knight = FigureOnTheDesk("Knight", "Black","B", 5)
        knight.RunToPosition("C", 7)

        var knightCondition = FigureOnTheDesk.Condition()
        knightCondition.inBattle = "Yes"
        knightCondition.canBump = "No"
        knightCondition.canGo = "No"

        knight.deleteFigure()

        val a = A()
        a.display()

        Log.d("tag", (Point(10,10) + Point(5,5)).toString())

        a.converter("*")
    }
}

//1 a
interface ChessFigure{
    var unit:String
    get() = this.toString()
    set(value){
        unit = value
    }

    fun chessStepToForward()
    fun chessStepToBack() = Log.d("tag", "step to back")
}

class ConcreteChessFigure: ChessFigure{
    override fun chessStepToForward() {
        Log.d("tag", "step to forward")
        //To change body of created functions use File | Settings | File Templates.
    }

    override fun chessStepToBack(): Int {
        Log.d("tag", "step to back")
        return 0
    }

    override var unit: String
        get() = super.unit
        set(value) {}

}

//1 b,c
class FigureOnTheDesk(_name:String){

    var name:String = ""
        /*get() {
            return name
        }
        set(value) {
            name = value
        }*/

    var color:String = ""
        /*get() {
            return color
        }
        set(value) {
            color = value
        }*/

    var posLetter:String? = ""
        /*get(){
            return posLetter
        }
        set(value) {
            posLetter = value
        }*/

    var posNumber:Int? = 0
        /*get(){
            return posNumber
        }
        set(value) {
            posNumber = value
        }*/

    //1 d
    init{
        if(_name == "rook" || _name == "knight"
            || _name == "bishop" || _name == "queen"
            || _name == "king" || _name == "pawn"){
            name = _name
        }
    }

    constructor(_name:String, _color:String, _posLetter:String, _posNumber:Int):this(_name){
        color = _color
        posLetter = _posLetter
        posNumber = _posNumber
    }

    //1 e
    fun RunToPosition(posLet:String, posNum:Int){
        posLetter = posLet
        posNumber = posNum
        toStepList()
        Log.d("tag","Figure run and change position")
    }

    var stepList = listOf("")

    //1 f
    fun toStepList(){
        stepList += "${this.name}: $posLetter + $posNumber"
        Log.d("tag","Figure added to list of steps")
    }

    //1 g
    class Condition{
        var inBattle:String = ""
            /*get() {
                return inBattle
            }
            set(value:String) {
                inBattle = value
            }*/

        var canBump:String = ""
            /*get() {
                return canBump
            }
            set(value:String){
                canBump = value
            }*/

        var canGo:String = ""
            /*get(){
                return canGo
            }
            set(value:String){
                canGo = value
            }*/
    }
}

//1 h
fun FigureOnTheDesk.deleteFigure(){
    this.posNumber = null
    this.posLetter = null
    Log.d("tag","Figure has been deleted")
}

//1)
object ChessBoard{
    var chessPositions = listOf<FigureOnTheDesk>()

    fun addFigure(figure: FigureOnTheDesk){
        chessPositions += figure
    }
}

//2)
data class Player(val name:String, val rating:Int, val wins:Int, val loses:Int){}



//3) a
class A{
    private lateinit var prop: String
    fun setUp() {
        prop = "100 + 200"
    }
    fun display() {
        if(::prop.isInitialized){
            Log.d("tag",prop)
        }
    }

    //3 b)
    override operator fun equals(other: Any?) : Boolean{
        return true
    }

    fun compareTo(other: A): Int{
        return compareValuesBy(this, other, A::prop)
    }

    //3 c)
    fun converter (which: String): Unit? {
        fun plus(){Log.d("tag","i'm a plus function")}
        fun minus() {Log.d("tag", "i'm a minus function")}
        fun divide() {Log.d("tag", "i'm a divide function")}
        fun multiply() {Log.d("tag", "i'm a multiple function")}

        if(which == "+")
            return plus()
        else if(which == "-")
            return minus()
        else if(which == "/")
            return divide()
        else if (which == "*")
            return multiply()
        else
            return null
    }

}

//3 b)
operator fun Point.plus(other: Point) : Point{
    return Point(x - other.x, y - other.y)
}





