//1
import AAA.BBB.CCC.FifthClass;
import AAA.BBB.CCC.FourthClass;
import AAA.BBB.SecondClass;
import AAA.BBB.ThirdClass;
//2
import AAA.BBB.CCC.*;
//3
import AAA.*;
import AAA.BBB.*;
import AAA.BBB.CCC.*;

import AAA.AAA2.*;
import AAA.AAA2.BBB2.*;
import AAA.AAA2.BBB2.CCC2.*;


public class Release {

    public static void main(String[] args) {

        AAA.FirstClass a1= new AAA.FirstClass(5);
        a1.print();
        AAA.BBB.SecondClass a2 = new SecondClass(7);
        a2.print();
        AAA.BBB.ThirdClass a3 = new ThirdClass(9);
        a3.print();
        AAA.BBB.CCC.FourthClass a4 = new FourthClass(11);
        a4.print();
        AAA.BBB.CCC.FifthClass a5 = new FifthClass(13);
        a5.print();
        //2
        FourthClass a04 = new FourthClass(15);
        a04.print();
        FifthClass a05 = new FifthClass(17);
        a05.print();
        //3
        FirstClass a01= new AAA.FirstClass(19);
        a01.print();

        //пакет с корнем внутри иерархии AAA
        System.out.println("---------------------------------------------");
        FirstClass2 b1= new FirstClass2(21);
        b1.print();
        SecondClass2 b2 = new SecondClass2(23);
        b2.print();
        ThirdClass2 b3 = new ThirdClass2(25);
        b3.print();
        FourthClass2 b4 = new FourthClass2(27);
        b4.print();
        FifthClass2 b5 = new FifthClass2(29);
        b5.print();
        //6
        System.out.println("---------------------------------------------");
        Adding adding = new Adding();
        adding.showOnlyValueFromAAApack();
        System.out.println("---------------------------------------------");
        //7
        Extending extending = new Extending(800);
        extending.print();
    }

}
