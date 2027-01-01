package Day32;
interface bicycle{
    int a = 90;
    void applyBreak(int decrement);
    void speedUp(int increment);
}
interface HornBicycle{
    void blowHornk3g();
    void blowHornmhn();
}
class Aovncycle implements bicycle,HornBicycle{
    void blowHorn(){
        System.out.println("pee pee pee pee");
    }
    public void applyBreak(int decreement){
        System.out.println("Applying Break");
    }
    public void speedUp(int increment){
        System.out.println("Applying speedUp");
    }
    public void blowHornk3g(){
        System.out.println("k3g pee pee pee");
    }
    public void blowHornmhn(){
        System.out.println("mhn po po po po");
    }
}
public class Interface_classes {
    static void main() {
        Aovncycle cyclepranay = new Aovncycle();
        System.out.println(cyclepranay.a);
        cyclepranay.blowHornk3g();
        cyclepranay.blowHornmhn();
    }

}
