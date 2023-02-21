package AAA.AAA2;

public class FirstClass2 {
    public int a;

    public FirstClass2(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println(this.getClass()+" "+a);
    }
}
