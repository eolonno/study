package AAA;

public class FirstClass {
    public int a;

    public FirstClass(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println(this.getClass()+" "+a);
    }
}
