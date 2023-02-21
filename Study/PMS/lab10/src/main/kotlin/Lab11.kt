fun lab11() {

    println("\n=================================")
    println("=============LAB 11==============")
    println("=================================\n")

    val king = ChessFigure("KING", "WHITE", Positions.A1)

    king.moveUp();
    king.moveDown();
    king.moveDown();
    king.moveUp();
    king.moveUp();

    king.figureCondition.isCanGo = true;
    king.figureCondition.isBattle = true;

    king.getFigureInfo();

    //функция расширения
    fun ChessFigure.clearPosition(cf: ChessFigure) {
        cf.position = null;
    }

    val a = A();
    a.display();
    a.converter("*");

}

/**
Создайте интерфейс для шахматной фигуры и реализуйте его в классе
шахматной фигуры. У интерфейса должно быть абстрактное свойство и
функция, а также функция с реализацией по умолчанию.
 **/
interface IChessFigure {
    var color: String
    var position: Positions?
    fun moveUp()
    fun moveDown()
    fun doNothing() = println("Did nothing")
}

/** Constructors
b)  Создайте класс, который описывает шахматную фигуру на игровом
    поле. В свойствах должно храниться имя фигуры, например «конь», цвет
    фигуры (можно быть представлено перечислением), координаты фигуры
    на игровом поле (буква и цифра, например E3). Предусмотрите вариант,
    когда фигура не расположена на игровом поле (м.б. null значения).
c)  Определите конструкторы основной и вспомогательный.

 **/
class ChessFigure(_name: String) : IChessFigure {

    //1c - вторичный конструктор
    constructor(_name: String, _color: String, _position: Positions) : this(_name) {
        this.color = _color
        this.position = _position
    }

    private var name: String

    override lateinit var color: String
    override var position: Positions? = null

    //инициализатор
    init {
        name = _name
    }

    private var moveStepNumber: Int = 1
    private var moveHistory: String = "Move History: ${System.lineSeparator()}"
    var figureCondition: FigureCondition = FigureCondition()

    /**Определите функции хода (выдает возможные координаты перехода).**/
    override fun moveUp() {
        moveStepNumber++
        println("Moving Up!")
        position = Positions.values().toList().shuffled().first();
        moveHistory += ("$moveStepNumber: Moving Up! - Position: $position ${System.lineSeparator()}") //1e
    }

    override fun moveDown() {
        moveStepNumber++
        println("Moving Down!")
        position = Positions.values().toList().shuffled().first();
        moveHistory += ("$moveStepNumber: Moving Down! - Position: $position ${System.lineSeparator()}") //1e
    }

    fun getFigureInfo() {

        println("----------- Figure INFO: -----------")

        println(
            "Figure name: ${this.name} ${System.lineSeparator()}" +
                    "Figure color: ${this.color} ${System.lineSeparator()}" +
                    "Figure position: ${this.position} ")

        println("isBattle: ${figureCondition.isBattle} ${System.lineSeparator()}" +
                "isCanFight: ${figureCondition.isCanFight} ${System.lineSeparator()}" +
                "isCanGo: ${figureCondition.isCanGo} ${System.lineSeparator()}")

        println(moveHistory);
    }

    /**
    Фигура должна обладать состоянием, которое определяет – находится
    ли она под боем, может ли она побить фигуру другого цвета, можно ли
    сделать ход. Состояние сделайте на основе внутреннего или
    вложенного класса, выбор обоснуйте
     **/
    class FigureCondition {
        var isBattle: Boolean = false
        var isCanFight: Boolean = false
        var isCanGo: Boolean = false
    }
}

enum class Positions {
    A1, A2, A3, A4, A5, A6, A7, A8, A9, A10,
    B1, B2, B3, B4, B5, B6, B7, B8, B9, B10,
    C1, C2, C3, C4, C5, C6, C7, C8, C9, C10;
}

data class Player(val name:String, val category:Int, val wins:Int, val loses:Int){}

//3a
class A{
    private lateinit var prop: String
    fun setUp() {
        prop = "100 + 200"
    }

    fun display() {
        if(::prop.isInitialized){
            println(prop)
        }
    }

    /**Перегрузка оператора = **/
    override operator fun equals(other: Any?) : Boolean{
        return true
    }

    //3 c.
    fun converter (which: String): Unit? {
        fun plus(){println("Plus function")}
        fun minus() {println("Minus function")}
        fun divide() {println("Divide function")}
        fun multiply() {println("Multiple function")}

        return when (which) {
            "+" -> plus()
            "-" -> minus()
            "/" -> divide()
            "*" -> multiply()
            else -> null
        }
    }

}

