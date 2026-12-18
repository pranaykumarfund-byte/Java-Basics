package Day19;

public class Methods {

//     with static method

//    static int logic(int x,int y){
//        int z;
//        if(x>y){
//            z = x+y;
//        }else{
//            z = (x+y)*5;
//        }
//        return z;
//    }
//    static void main() {
//        int a = 5;
//        int b = 6;
//        int c;
//        c = logic(a,b);
//        System.out.println(c);
//    }

//    without static method

    int logic(int x,int y){
        int z;
        if(x>y){
            z = x+y;
        }else{
            z = (x+y)*5;
        }
        x = 6667;
        y = 9989;
        return z;
    }

    static void main() {
        int a = 5;
        int b = 7;
        int c;

        Methods obj = new Methods();
        c = obj.logic(a,b);
        System.out.println(c);
        System.out.println(a+" "+b);
    }
}
