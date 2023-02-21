package AAA.BBB;

public class ThirdClass {
    public int a;

    public ThirdClass(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println(this.getClass()+" "+a);
    }
}
