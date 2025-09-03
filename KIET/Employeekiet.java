package KIET;

public class Employeekiet {
    public String Emp_name;
    private int salary;
    protected int emp_id;
    String organisation;

    void Employeedata()
    {
        System.out.println("Details of Kiet Employees are :"+emp_id+" "+Emp_name+" "+ salary);
    }
    public static void main(String[] args){
        Employeekiet ek = new Employeekiet();
        ek.emp_id=2;
        ek.Emp_name="Sharma ji";
        ek.salary=999999;
        ek.organisation="ppp";
        ek.Employeedata();
    }

}
