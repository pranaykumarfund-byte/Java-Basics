package Day31;
abstract class parent2{
    public parent2(){
        System.out.println("I am parent2 ka constructor");
    }
    public void sayHello(){
        System.out.println("Hello");
    }
    abstract public void greet1();
    abstract public void greet2();
}
class child2 extends parent2{
    public void greet1(){
        System.out.println("good morning");
    }
    public void greet2(){
        System.out.println("good afternoon");

    }
}
class child22 extends parent2{
    public void hello(){
        System.out.println("hello");
    }
    public void greet1(){
        System.out.println("HI");
    }
    public void greet2(){
        System.out.println("HEY");
    }
}
abstract class childs3 extends parent2{
    public void greet1(){
        System.out.println("hello");
    }
    public void greet(){
        System.out.println("Iam abstract methode ,coming from abstract class");

    }
}
public class Abstract_classes {
    static void main() {
//        parent2 p2 = new parent2(); --> not allowed
        child2 c2 = new child2();
        child22 c22 = new child22();
//        child3 abc3 = new child3(); --> not allowed
        c2.greet1();
    }
}
