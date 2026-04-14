import java.util.Scanner;
class SimpleInterest {
    double principal;
    double rate;
    double months;
   
    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        rate = sc.nextDouble();

        System.out.print("Enter number of months: ");
        months = sc.nextDouble();
    }

    // Method to calculate and display result
    void calculate() {
        double years = months / 12;
        double interest = principal * (rate / 100) * years;
        double balance = principal + interest;

        System.out.println("Total Interest = " + interest);
        System.out.println("Final Balance = " + balance);
    }
}

public class p1
 {
    public static void main(String[] args) {

        SimpleInterest obj = new SimpleInterest(); 
        obj.getData();      
        obj.calculate();  
    }
}
 



