package Day11;
import java.util.Scanner;
public class conditions {
    static void main() {
        int age;
        System.out.println("Enter your age");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        if(age>50){
            System.out.println("You are experienced");
        }
        else if(age>40){
            System.out.println("Your are smei-experienced");
        }
        else if(age>25){
            System.out.println("you are smei-semi experienced");
        }
        else{
            System.out.println("You are not experienced");
        }
    }
}
