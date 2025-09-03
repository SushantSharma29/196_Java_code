class InvalidEmployeeId extends Exception{
    InvalidEmployeeId(String message){
        super(message);
    }
}

//Employee Class
class employee{
    int empId;
    String Name;

    employee(int empId,String Name) throws InvalidEmployeeId{
        if(empId<=0){
            throw new InvalidEmployeeId("Employee ID must be positive");
        }
        this.empId = empId;
        this.Name=Name;
        System.out.println("Employee created: "+empId+" - "+Name);
    }

}

public class Exceptionuserdefined {
    public static void main(String[] args) {
        try{
            employee e1 = new employee(101,"Sushant");
            employee e2 = new employee(0,"Sharma Ji");
        } catch(InvalidEmployeeId e){
            System.out.println("Custom Exception: "+e);
        }
    }
    
}
