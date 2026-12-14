package Day15;

public class Practice_set_5 {
    static void main() {

//        Problem 1

//        int n = 5;
//        for(int i = n;i>0;i--){
//            for(int j=0;j<i;j++){
//                System.out.println("*");
//            }
//            System.out.println("\n");
//        }

//        Problem 2

//        int sum = 0;
//        int n = 6;
//        for(int i = 0;i<n;i++){
//            sum = sum+ (2*i);
//        }
//        System.out.println("Sum of even numbers is :");
//        System.out.println(sum);

//        problem 3

//        int n=5;
//        for(int i = 1;i<=10;i++){
//            System.out.printf("%d X %d = %d\n",n,i,n*i);
//        }

//        Problem 4

//        int n =10;
//        for(int i = 10;i>=1;i--){
//            System.out.printf("%d X %d = %d\n",i,n,i*n);
//        }

//        Problem 5

//        int n = 5;
//        int i = 1;
//        int factorial_n = 1;
//        while(i<=n){
//            factorial_n *= i;
//            i++;
//        }
//        System.out.printf("factorial of n is:\n");
//        System.out.println(factorial_n);;

        int n = 8;
        int sum  = 0;
        for(int i = 1;i<=10;i++){
            sum+=n*i;
        }
        System.out.println(sum);


    }
}
