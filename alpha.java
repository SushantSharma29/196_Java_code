
public class alpha {
    int id;
    String Name;

    public void displaymethod() {
        System.out.println("Hello from display method");
        System.out.println("Details are: " + id + " " + Name);
    }
    public void seen()
    {
        
    }

    public static void main(String[] args) {
        alpha a1= new alpha();
        a1.id=101;
        a1.Name="Sushant";
        a1.displaymethod();
    }
}