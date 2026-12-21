package Day22;

public class Problems_java_methods {

//    problem 1

    static  void multiplication(int n){
        for(int i = 0;i<=10;i++){
            System.out.format("%d X %d = %d\n",n,i,n*i);
        }
    }

//    problem 2

    static void pattern(int n){
        for(int i = 0;i<=10;i++){
            for(int j=0;j<i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

//    problem 3

    static int sumRec(int n){
        if(n == 1){
            return 1;
        }
        return n+sumRec(n-1);
    }

//    problem 4

    static int fib(int n){
        if(n==1 || n==2){
            return n-1;
        }else{
            return fib(n-1)+fib(n-2);
        }
    }

//    problem 5

    static void pattern_rec(int n){
        if(n>0){
            pattern_rec(n-1);
            for(int i = 0;i<n;i++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void main() {
//        multiplication(6);
//        pattern(7);
//        int c = sumRec(10);
//        System.out.println(c);
//        int c = fib(7);
//        System.out.println(c);
        pattern_rec(8);
    }
}
