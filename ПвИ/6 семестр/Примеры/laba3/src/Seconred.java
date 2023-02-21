

class Examplesc {
    public static final double PI = 3.14;

    public static double makeQuadDouble(double a) {
        return a * a;
    }
}

class Secondred {


    public static void main(String[] args) {
        int[] xx = new int[10];
        for (int i = 0; i < xx.length; i++) {
            xx[i] = i;


        }
        for (int i = 0; i < xx.length; i++) {
            System.out.println(xx[i]);
        }

        System.out.println("----------------------------");

        int[][] xx2 = new int[5][5];
        for (int i = 0; i < xx2.length; i++) {
            for (int j = 0; j < xx2[i].length; j++) {
                xx2[i][j] = i + j;
            }
        }
        for (int i = 0; i < xx2.length; i++) {
            System.out.println(" ");
            for (int j = 0; j < xx2[i].length; j++) {
                System.out.print(xx2[i][j]);
            }
        }

        System.out.println("\n--------битовые-----------");
        short a = 60;
        short b = 13;
        System.out.println("a(60) >>> 2 = " + (a >>> 2));
        System.out.println("a(60) <<= 2 = " + (a <<= 2));
        System.out.println("a(60) ^= b(13) = " + (a ^= b));
        System.out.println("a(60) & b(13) = " + (a & b));
        System.out.println("~b(13) = " + (~b));
        System.out.println("\n--------bool-----------");
        boolean tr = true;
        boolean fl = false;
        System.out.println(tr || fl);
        System.out.println(tr && fl);
        System.out.println(a);
        System.out.println(a == 60 ? "a = 60" : "a != 60");
        System.out.println("\n-------------------");
        int num = 3;
        switch (num) {

            case 1:
                System.out.println("число равно 1");
                break;
            case 2:
                System.out.println("число равно 2");

                break;
            case 3:
                System.out.println("число равно 3");
                break;
            default:
                System.out.println("число не равно 1, 2, 3");
        }
        do {
            System.out.println(Math.PI);
        }
        while (false);

        int ten = 10;
        while (ten > 0) {
            System.out.println(ten);
            ten--;
        }
        System.out.println("----------------------------");
        System.out.println(Examplesc.makeQuadDouble(Examplesc.PI));


    }

}

