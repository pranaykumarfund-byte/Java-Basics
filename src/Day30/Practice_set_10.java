package Day30;
class circle{
    public int radius;
    circle(){
        System.out.println("I am not parm of circle");
    }
    circle(int r){
        System.out.println("I am pameterized constructor");
        this.radius=r;
    }
    public double area(){
        return Math.PI*this.radius*this.radius;
    }
}
class cylinder1 extends circle{
    public int height;
    cylinder1(int r,int h){
        super(r);
        System.out.println("I am cylinder1 parameterized constructor");
        this.height=h;
    }
    public double volume(){
        return Math.PI*this.radius*this.radius*this.height;
    }
}
public class Practice_set_10 {
    static void main() {
        cylinder1 obj = new cylinder1(12,34);
        System.out.println(obj.area());
        System.out.println(obj.volume());
    }
}
