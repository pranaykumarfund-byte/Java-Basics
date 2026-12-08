package Day10;

public class Logical_Relational {
    static void main() {
        boolean a = true;
        boolean b = false;
        if(a&&b){
            System.out.println("Y");
        }
        else{
            System.out.println("N");
        }
        boolean c = true;
        boolean d = false;
        if(c || d) {
            System.out.println("Y");
        }
        else{
            System.out.println("N");
        }
        System.out.println(!a);
        System.out.println(!b);
    }
}
