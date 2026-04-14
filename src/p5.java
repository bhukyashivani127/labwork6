// Create a Bank class with methods deposit & withdraw. The deposit method would accept attributes amount
// & balance & returns the new balance which is the sum of amount & balance. Similarly, the withdraw method
// would accept the attributes amount & balance & returns the new balance ‘balance – amount’ if balance > =
// amount or return 0 otherwise.
class bank{

    int balance;

bank(int balance){
        this.balance = balance;
    }
    void deposit(int amount){
    balance = balance + amount;
    System.out.println("deposited amount = "+ amount);
    System.out.println("total  amount = "+ balance);
}
void withdraw(int amount ){
  balance = balance - amount;
  System.out.println("dwithdrawn amount = "+ amount);
  System.out.println("total  amount left after withdrawal  = "+ balance);
    
}
}


public class p5 {
    public static void main(String[] args) {
        bank bank1 = new bank(500000);
        bank1.deposit(2000000);
        bank1.withdraw(30000);

    }
}
