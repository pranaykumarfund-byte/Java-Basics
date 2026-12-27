package Day27;
class base1{
    base1(){
        System.out.println("I am a base constructor");
    }
    base1(int x){
        System.out.println("iam a overloaded constructor");
    }
}
class derived1 extends base1{
    derived1(){
        System.out.println("iam a derived constructor");
    }
    derived1(int x,int y){
        super(x);
        System.out.println("iam a derived overloaded constructor");
    }
}
class childOfDerived extends derived1{
    childOfDerived(){
        System.out.println("iam a child of derived constructor");
    }
    childOfDerived(int x,int y,int z){
        super(x,y);
        System.out.println("iam a child of derived overloaded constrector");
    }
}
public class Constr_inherit {
    static void main() {
//        childOfDerived c = new childOfDerived();
        childOfDerived c = new childOfDerived(1,2,3);
    }
}
