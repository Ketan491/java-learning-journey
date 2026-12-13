class BankAccount {
  String accountHolder;
  double balance;

  BankAccount(String accountHolder, double balance) {
    this.accountHolder = accountHolder;
    this.balance = balance;
  }

  void deposit(double amount) {
    if (amount > 0) {
      balance += amount;
    }
  }

  void displayBalance() {
    System.out.println(accountHolder + ": " + balance);
  }

}

public class BankAcc {
  public static void main(String[] args) {
    BankAccount account = new BankAccount("Rohan", 1000);
    account.deposit(500);

    account.displayBalance();
  }
}
