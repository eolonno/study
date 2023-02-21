package AAA.BBB.CCC;

public class FourthClass {
    public int a;

    public FourthClass(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println(this.getClass()+" "+a);
    }
}
