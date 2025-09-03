import java.util.Scanner;

class employeeencap{
private int account_balance;
private int upi_pin=989788;

public void setbalance(int balance){
    Scanner sc=new Scanner(System.in);
    System.out.println("Please enter upi pin");
    int pin =sc.nextInt();
    if(pin==upi_pin){
        account_balance=balance;
        System.out.println("Congratulation Salary is credited");
    }
    else {
        System.out.println("Salary not credited");
    }
}
public int getbalance(){
    Scanner sc=new Scanner(System.in);
    System.out.println("To know the balanceplease enter UPI Pin");
    int pin = sc.nextInt();
    if(pin==upi_pin){
        System.out.println("Available balance is "+account_balance);
        return account_balance;
    }
    else{
        System.out.println("Wrong Pin : Unable to fetch balance");
    }
    return -1;
}
}

public class Encapusulation {
    public static void main(String[] args) {
        employeeencap ec= new employeeencap();
        ec.setbalance(100000);

        ec.getbalance();
    }
}
