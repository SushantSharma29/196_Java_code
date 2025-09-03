//import javax.swing.plaf.metal.MetalBorders.ScrollPaneBorder;

class employee{
    int id;
    String name;
    String Organisation;
     
    void details()
{
    System.out.println(name+"\n"+id+"\n"+Organisation);
}
}
class faculty extends employee {

    String dept;
    String Subject;

    void Facultydetails(){
         System.out.println("Department is : "+dept+"\nSubject is "+ Subject);
    }

}

public class inheritancesingle {
    public static void main(String[] args) {
        faculty f1 = new faculty();
        f1.id=101;
        f1.name="Sushant";
        f1.Organisation="PPP";
        f1.dept="AIML";
        f1.Subject="Maths";
        f1.details();
        f1.Facultydetails();
        
    }
}
