public class AAA {
    public int firstVariable;

    public AAA(Integer integerVariable) throws ExceptionAAA1 {
        if (integerVariable == 0) throw new ExceptionAAA1();

    }

    public void method(int x) throws ExceptionAAA2, ExceptionAAA3 {

        if (x == 0) throw new ExceptionAAA2();
        else if (x < 0) throw new ExceptionAAA3();
        else System.out.println(x);
    }

    public static void main(String[] args) {
        try {
            AAA aaa = new AAA(3);
            aaa.method(3);
            System.out.println(aaa.firstVariable);

            AAA aaa2 = new AAA(0);
            aaa2.method(0);
            System.out.println(aaa2.firstVariable);

            AAA aaa3 = new AAA(3);
            aaa3.method(-4);
            System.out.println(aaa3.firstVariable);
        } catch (ExceptionAAA1 e) {
            System.out.println(e.getMessage());
        } catch (ExceptionAAA2 e) {
            System.out.println(e.getMessage());
        } catch (ExceptionAAA3 e) {
            System.out.println(e.getMessage());
        }

    }
}

class ExceptionAAA1 extends Exception {

    public ExceptionAAA1() {

    }

    public String getMessage() {
        return "ERROR";
    }

    public void printStackTrace() {
        super.printStackTrace();
    }

    public String toString() {
        return "My String" + this.toString();
    }
}

class ExceptionAAA2 extends Exception {

    public ExceptionAAA2() {

    }

    public String getMessage() {
        return "ERROR";
    }

    public void printStackTrace() {
        super.printStackTrace();
    }

    public String toString() {
        return "My String" + this.toString();
    }
}

class ExceptionAAA3 extends Exception {

    public ExceptionAAA3() {

    }

    public String getMessage() {
        return "ERROR";
    }

    public void printStackTrace() {
        super.printStackTrace();
    }

    public String toString() {
        return "My String" + this.toString();
    }
}