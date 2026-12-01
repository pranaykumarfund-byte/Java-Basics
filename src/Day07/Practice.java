package Day07;
import java.util.Scanner;
public class Practice {
    static void main() {
//        Q1
        float a = 7/4*9/2;
        System.out.println(a);
        float b = 7/4.0f*9/2.0f;
        System.out.println(b);
//        q2
        char grade = 'B';
        grade = (char)(grade+8);
        System.out.println(grade);
        grade = (char)(grade-8);
        System.out.println(grade);
//        3
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int p = sc.nextInt();
        System.out.println(p>8);
        System.out.println(7*49/7+35/7);

    }

}
