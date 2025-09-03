public class Employeecopyconstructor {
    int emp_id;
    String Emp_name;
    Employeecopyconstructor(int i, String name){
        emp_id=i;
        Emp_name=name;
    }
    void printInfo(){
        System.out.println("Details of Employeee are "+emp_id+" "+Emp_name);
    }
    
    public static void main(String[] args){
        Employeecopyconstructor ecc= new Employeecopyconstructor(50,"Sushant Sharme");
        ecc.printInfo();

        // Employeecopyconstructor copy;
        // copy=ecc;
        // copy.printInfo();
        
        // copy.emp_id=2;
        // copy.Emp_name="Sharma ji";
        // System.out.println("Details after change by copy: ");
        // copy.printInfo();
        // ecc.printInfo();
        


    }
}
