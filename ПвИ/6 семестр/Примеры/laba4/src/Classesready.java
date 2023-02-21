
class CCC {
    public int x;
    private int y;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    private int getY() {
        return y;
    }

    private void setY(int y) {
        this.y = y;
    }

    public CCC(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public CCC() {
        this.x = 0;
        this.y = 0;
    }

    public int sum() {
        return x + y;
    }

    public int mult() {
        return x * y;
    }

    public static int ssub(int x, int y) {
        return x - y;
    }

}


class DDD extends CCC {
    public int x;
    private int y;

    public DDD() {
        super();
        this.x = 1;
        this.y = 1;
    }

    public int sum() {
        return x + y + super.sum();
    }

    public int culc() {
        return x * y + mult();
    }

    public DDD(int x, int y) {
        super(x, y);
    }

}


public class Classesready {

    public static void main(String[] args) {
        CCC ccc1 = new CCC(4, 2);
        CCC ccc2 = new CCC();
        System.out.println(ccc1.sum());
        System.out.println(ccc2.sum());
        System.out.println(CCC.ssub(5,4));

        DDD ddd1 = new DDD(8, 5);
        DDD ddd2 = new DDD();


        System.out.println(ddd2.sum());
        System.out.println(ddd2.culc());

    }
}
