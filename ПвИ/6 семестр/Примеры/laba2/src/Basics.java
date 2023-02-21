import java.util.Scanner;
public class Basics {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int a1 = inp.nextInt();
        int b1 = inp.nextInt();
        System.out.println(Math.pow(a1, 2) - Math.pow(b1, 2));

        float a2 = inp.nextFloat();
        float b2 = inp.nextFloat();
        System.out.println(Math.pow(a2, 3) - Math.pow(b2, 3));

        double a3 = inp.nextDouble();
        double b3 = inp.nextDouble();
        System.out.println(Math.pow(a3, 4) - Math.pow(b3, 4));

        System.out.println("--------------------------------");
        char c = 'C';
        char d = 'D';
        System.out.println((int)c+(int)d);
        System.out.println((int)c-(int)d);

    }
}
