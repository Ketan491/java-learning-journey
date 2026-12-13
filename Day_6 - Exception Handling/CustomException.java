class InsufficientBalanceException extends Exception {

  public InsufficientBalanceException(String message) {
    super(message);
  }
}

class BankAccount {

  private double balance = 5000;

  public void withdraw(double amount)
      throws InsufficientBalanceException {

    if (amount <= 0) {
      throw new IllegalArgumentException(
          "Amount must be greater than zero.");
    }

    if (amount > balance) {
      throw new InsufficientBalanceException(
          "Insufficient balance.\nAvailable: " + balance);
    }

    balance -= amount;

    System.out.println("Withdrawal successful.");
    System.out.println("Balance: " + balance);
  }
}

public class CustomException {
  public static void main(String[] args) {

    BankAccount account = new BankAccount();

    try {
      account.withdraw(6000);
    } catch (InsufficientBalanceException | IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }

    System.out.println("Program continues.");
  }
}
