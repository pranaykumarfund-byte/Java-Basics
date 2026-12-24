package Day24;
class myEmployee{
    private int id;
    private String name;
    public void setName(String n){
        this.name=n;
    }
    public String getName(){
        return name;
    }
    public void setId(int i){
        this.id=i;
    }
    public int getId(){
        return id;
    }
}
public class Access_Modifiers {
    static void main() {
        myEmployee pranay = new myEmployee();
        pranay.setName("Pranay kumar");
        System.out.println(pranay.getName());
        pranay.setId(250);
        System.out.println(pranay.getId());
    }
}
