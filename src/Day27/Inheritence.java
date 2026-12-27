package Day27;
class base{
    public int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }
    public void printMe(){
        System.out.println("I am a constructor");
    }
}
class derived extends base{
    public int y;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
public class Inheritence {
    static void main() {

//        base

//        base b = new base();
//        b.setX(34);
//        System.out.println(b.getX());

//        Derived base

        derived d = new derived();
        d.setX(45);
        System.out.println(d.getX());
    }
}
