package Day25;
class MyMainEmployee{
    private int id;
    private String name;

//    Overloading Constructors

    public MyMainEmployee(){
        id = 240;
        name="Pranay Kumar";

    }
    public MyMainEmployee(int myId){
        id=myId;
        name="Rahul";
    }
    public MyMainEmployee(String myName,int myId){
        id=myId;
        name=myName;
    }
    public void setId(int i){id=i;}
    public void setName(String n){name=n;}
    public int getId(){return id;}
    public String getName(){return name;}
}
public class Constructor {
    static void main() {
        MyMainEmployee pranay = new MyMainEmployee();
        MyMainEmployee rahul = new MyMainEmployee(234);
        MyMainEmployee ramu = new MyMainEmployee("Ramy",678);
//        pranay.setId(345);
//        pranay.setName("pranay kumar");
        System.out.println(pranay.getId());
        System.out.println(pranay.getName());
        System.out.println(rahul.getName());
        System.out.println(rahul.getId());
        System.out.println(ramu.getName());
        System.out.println(ramu.getId());
    }
}
