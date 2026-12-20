package Day21;

public class Recursion {
    static int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }else{
            return n*factorial(n-1);
        }
    }
//    static int factorial(int n){
//        if(n==0 || n==1){
//            return 1;
//        }else{
//            int product = 1;
//            for(int i = 1;i<=n;i++){
//                product*=i;
//            }
//            return product;
//        }

//    }

    static void main() {
        System.out.println("Value of factorial  6 is:"+factorial(6));
    }
}
