package Day14;

public class Break_and_Continue {
    static void main() {
//        using foor loop

//        int n = 5;
//        for(int i = 0;i<=n;i++){
//            System.out.println(i);
//            System.out.println("Java is great");
//            if(i==2){
//                System.out.println("Ending the loop");
//                break;
//            }
//        }
//        System.out.println("Loop ends here!");

//        using while loop!

//        int i = 0;
//        while(i<5){
//            System.out.println(i);
//            System.out.println("Java is great!");
//            if(i==2){
//                System.out.println("Ending the loop");
//                break;
//            }
//            i++;
//        }
//        System.out.println("Loop ends here!");
//
////        using do_while loop!
//
//        int i = 0;
//        do{
//            System.out.println(i);
//            System.out.println("java is great!");
//            if(i==3){
//                System.out.println("Ending the loop using break!");
//                break;
//            }
//            i++;
//        }while(i<5);
//        System.out.println("Loop ends here!");
//
////        for loop using continue!

        int n = 5;
        for(int i = 0;i<=n;i++){
            if(i==2){
                System.out.println("Skip 2nd loop");
                continue;
            }
            System.out.println(i);
            System.out.println("Java is great");
        }

    }
}
