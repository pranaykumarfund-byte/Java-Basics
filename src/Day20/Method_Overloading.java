package Day20;

public class Method_Overloading {
    static void change(int a){
        a = 98;
    }
    static void helloworld(){
        System.out.println("hello world");
    }
    static void change_arr(int [] arr){
        arr[0] = 89;
    }
    static void foo(){
        System.out.println("Good morning bro!");
    }
    static void foo(int a){
        System.out.println("Good morning "+ a +" bro!");
    }
    static void foo(int a,int b){
        System.out.println("Good morning "+a+" bro!");
        System.out.println("Good morning "+b+" bro!");
    }
    static int foo(int a,int b,int c){
        System.out.println("Good morning "+a+" bro!");
        System.out.println("Good morning "+b+" bro!");
        return 0;
    }

    static void main() {
//        no change case

//        helloworld();
//        int [] marks = {23,45,67,87};
//            int x = 78;
//            change(x);
//            System.out.println("The value of x after runnimg change is - "+x);
//
//        change case

//        int [] arr ={12,89,78,45};
//        change_arr(arr);
//        System.out.println(arr[0]);

//        Overloading case
        foo();
        foo(400);
        foo(200,899);




    }

}
