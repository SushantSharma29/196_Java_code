 class EmployeePoly {
    String employee_name;
    void details(){
        System.err.println("Name: "+employee_name);
    }
    void details(int salary){
        System.out.println("Salary: "+salary);
    }
    void details(String company,int salary){
        System.out.println("Company: "+company);
    } 
    void details(int salary,String company){
        System.out.println("Company: "+company);
    } 
}
class faculty extends EmployeePoly{
    void details(){
        System.out.println("Welcome faculty");
    }
}


public class polymorphism{
    public static void main(String[] args){
        // EmployeePoly emp= new EmployeePoly();
        // emp.employee_name="Sushant";
        // emp.details();
        // emp.details(10000000);
        // emp.details("TCS");
        faculty f = new faculty();
        f.employee_name="Sushant";
        f.details("Sushant",1000000);

    }
}
