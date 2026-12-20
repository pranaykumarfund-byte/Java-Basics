package Day21;

public class VarArgs {
//    static int sum(int ...arr){
//        int result = 0;
//        for(int ele :arr){
//            result+=ele;
//        }
//        return result;
//    }
    static int sum(int a,int ...arr){
        int result = a;
        for(int el :arr){
            result += el;
        }
        return result;
    }

    static void main() {
        System.out.println("Sum of 4,5,6 and 7 is:"+sum(4,5,6,7));

    }
}
