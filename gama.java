public class gama{
    int id;
    String Name;
    gama(){
        System.out.println("Details are "+id+" "+Name);
    }
    gama(int id, String Name){
        this.id=id;
        this.Name=Name;
    }
 public void displaymethod() {
        System.out.println("Hello from display method");
        System.out.println("Details are: " + id + " " + Name+"\n-----------------------------");
    }
    public void seen()
    {
        
    }

    public static void main(String[] args) {
        gama a1= new gama();
        a1.id=101;
        a1.Name="Sushant";
        a1.displaymethod();

        gama a2 = new gama();
        a2.id=102;
        a2.Name="Sushant Sharma";
        a2.displaymethod();

        gama a3= new gama(108,"Sharma Ji");
        a3.displaymethod();

    }
}