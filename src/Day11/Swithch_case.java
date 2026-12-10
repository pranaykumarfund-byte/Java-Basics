package Day11;
import java.util.Scanner;
public class Swithch_case {
    static void main() {
        int age;
        System.out.println("Enter your age");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        switch (age) {
            case 18 -> System.out.println("You are adult");
            case 23 -> System.out.println("get a job");
            case 60 -> System.out.println("get a retaired");
            default -> System.out.println("Build your own path");
        }
        System.out.println("Thanks for using my java code");
    }
}
