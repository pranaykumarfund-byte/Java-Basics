package Day07;
import java.util.Scanner;
public class String_basics {
    static void main(String[] args) {
//        1
        String name = new String("Hello");
        System.out.println(name);
//        2
        String name1 = "pranay";
        System.out.println(name1);
//        3
        int a  = 9;
        float b = 5.679f;
//        System.out.printf("The value of a is %d and value of b is %f",a,b);
        System.out.format("The value of a is %d and value of b is %8.2f",a,b);
//        4
        Scanner sc = new Scanner(System.in);
//        String str = sc.next();
        String str = sc.nextLine();
        System.out.println(str);

    }
}
