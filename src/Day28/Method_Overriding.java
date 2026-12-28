package Day28;
class A{
    public int pranay(){
        return 67;
    }
    public void meth2(){
        System.out.println("Iam a meth2 of class A");
    }
}
class B extends A{
    @Override
    public void meth2(){
        System.out.println("Iam a meth2 of class B");
    }
    public void meth3(){
        System.out.println("Iam meth3 of class B");
    }
}
public class Method_Overriding {
    static void main() {
        A a = new A();
        a.meth2();

        B b = new B();
        b.meth2();
    }
}
