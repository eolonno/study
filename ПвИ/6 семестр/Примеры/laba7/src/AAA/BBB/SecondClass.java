package AAA.BBB;

public class SecondClass {
    public int a;

    public SecondClass(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println(this.getClass()+" "+a);
    }
}
