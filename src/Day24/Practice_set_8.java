package Day24;
class Employee{
    int salary;
    String name;
    public int getSalary(){
        return salary;
    }
    public void setName(String n){
        name=n;
    }
}
class cellPhone{
    public void ring(){
        System.out.println("Ringing ...");
    }
    public void vibrate(){
        System.out.println("Vibrating ...");
    }
    public void callFriend(){
        System.out.println("Calling Makulu");
    }
}
class square{
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }
}
class Tommy{
    public void hit(){
        System.out.println("Hitting the enemy");
    }
    public void run(){
        System.out.println("Running from the enemy");
    }
    public void fire(){
        System.out.println("Firing on hte enemy");
    }
}
public class Practice_set_8 {
    static void main() {

//        Problem 1

//        Employee pranay = new Employee();
//        pranay.setName("Pranay Kumar");
//        pranay.salary=897;
//        System.out.println(pranay.getSalary());
//        System.out.println(pranay.name);

//        problem 2

//        cellPhone asus = new cellPhone();
//        asus.ring();
//        asus.vibrate();
//        asus.callFriend();

//        problem 3

//        square sq = new square();
//        sq.side = 3;
//        System.out.println(sq.area());
//        System.out.println(sq.perimeter());

//        problem 4

        Tommy player1 = new Tommy();
        player1.run();
        player1.fire();
        player1.hit();

    }
}
