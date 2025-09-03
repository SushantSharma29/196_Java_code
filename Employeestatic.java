public class Employeestatic {
    int Emp_id;
    static String org;
    void details(){
        System.out.println("ID "+Emp_id+" "+"Organisation is : "+org);
    }
    public static void main(String[] args)
    {
        Employeestatic.org="Kiet";
        Employeestatic es = new Employeestatic();
        es.Emp_id=101;
        es.details();
    }
}
