package AAA.BBB.CCC;

public class FifthClass {
    public int a;

    public FifthClass(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println(this.getClass()+" "+a);
    }
}
