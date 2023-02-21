package AAA.AAA2.BBB2;

public class SecondClass2 {
    public int a;

    public SecondClass2(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println(this.getClass()+" "+a);
    }
}