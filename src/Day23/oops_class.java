package Day23;
class Employee{
    int id;
    String name;
    int salary;
    public void printDetails(){
        System.out.println("My id is "+id);
        System.out.println("and my name is "+name);
        System.out.println("any my salary is "+salary);
    }
    public int getSalary(){
        return salary;
    }
}
public class oops_class {
    static void main() {
        System.out.println("Our first class");
        Employee pranay = new Employee();
        Employee jon = new Employee();

        pranay.id = 89;
        pranay.name = "Pranay Kumar";
        pranay.salary = 23000;

        jon.id = 89;
        jon.name = "jon deep";
        jon.salary = 45000;

        pranay.printDetails();
        pranay.printDetails();

        int Psalary = pranay.getSalary();
        System.out.println("Pranay Salary is "+Psalary);
        int Jsalary = jon.getSalary();
        System.out.println("Jon Salary is "+Jsalary);

    }
}
