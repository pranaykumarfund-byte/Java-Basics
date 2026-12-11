package Day12;
import java.util.Scanner;
public class Practice_set_4 {
    static void main() {
//        problem 1
//        byte m1,m2,m3;
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your chem marks:");
//        m1 = sc.nextByte();
//        System.out.println("Enter you phy marks:");
//        m2 = sc.nextByte();
//        System.out.println("Enter your math marks");
//        m3 = sc.nextByte();
//        float avg = (m1+m2+m3)/3.0f;
//        System.out.println("Your % id:"+avg);
//        if(avg>=40 && m1>=33 && m2>=33 && m3>=33){
//            System.out.println("Congratn you passed");
//        }else{
//            System.out.println("Bad luck!, Try again");

//        problem 2
//        System.out.println("Enter your annual amount");
//        float tax = 0;
//        float income = sc.nextFloat();
//        if(income<=2.5){
//            tax = tax+0;
//        }
//        else if(income>2.5f && income<=5f){
//            tax = tax+0.05F*(income-2.5f);
//        }
//        else if(income>5f && income<=10){
//            tax = tax + 0.05f*(5.0f-2.5f);
//            tax = tax+ 0.2f*(income-5f);
//        }
//        else if(income>10){
//            tax = tax+0.05f*(5.0f-2.5f);
//            tax = tax+0.2f*(10.0f-5f);
//            tax = tax+0.3f*(income-10.0f);
//        }
//        System.out.println("Your total is :"+tax);

//        problem 3
//        Scanner sc = new Scanner(System.in);
//        int day = sc.nextInt();
//        switch (day){
//            case 1 -> System.out.println("Monday");
//            case 2 -> System.out.println("Tuesday");
//            case 3 -> System.out.println("Wednesday");
//            case 4 -> System.out.println("Thursday");
//            case 5 -> System.out.println("Friday");
//            case 6 -> System.out.println("Saturday");
//            case 7 -> System.out.println("Sunday");

//        }

//        problem 4

        Scanner sc = new Scanner(System.in);
        String website = sc.next();
        if(website.endsWith(".cpp")){
            System.out.println("its,C++ file");
        }
        else if(website.endsWith(".py")){
            System.out.println("its,python file");
        }
        else if(website.endsWith(".java")){
            System.out.println("its,Java file");
        }


    }
}
