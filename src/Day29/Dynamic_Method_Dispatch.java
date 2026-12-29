package Day29;
class phone{
    public void showTime(){
        System.out.println("Good morning");
    }
    public void on(){
        System.out.println("Turning on phone...");
    }
}
class Smartphone extends phone{
    public void music(){
        System.out.println("Sari ga ma pa");
    }
    public void on(){
        System.out.println("Turning on Smartphone...");
    }
}
public class Dynamic_Method_Dispatch {
    static void main() {
        phone obj = new Smartphone();
//        Smartphone obj1 = new phone();
        obj.on();
//        obj.music();
        obj.showTime();
    }
}
