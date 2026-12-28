package Day28;
class EkClass{
    int a;

    public int getA() {
        return a;
    }
    EkClass(int a){
        this.a = a;
        System.out.println("iam a constructor");
    }
}
class DoClass extends EkClass{
    DoClass(int c){
        super(c);
        System.out.println("iam derived constructor");
    }
}
public class this_super {
    static void main() {
//        EkClass e = new EkClass(67);
//        System.out.println(e.getA());
        DoClass d = new DoClass(98);

    }
}
