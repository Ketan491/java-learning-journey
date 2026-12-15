import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {

  public InvalidPaymentException(String message) {
    super(message);
  }
}

public class StudentFeeManagement {

  // Method to validate input
  public static double validateAmount(
      Scanner sc, String message) {

    double amount = 0;

    while (true) {

      try {
        System.out.print(message);

        amount = Double.parseDouble(sc.nextLine());

        if (amount < 0) {
          throw new InvalidPaymentException(
              "Amount cannot be negative!");
        }

        return amount;

      } catch (NumberFormatException e) {
        System.out.println("Invalid input! Enter numbers only.");
      } catch (InvalidPaymentException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  // Method to calculate payment
  public static double calculatePayment(
      double fee, double paid,
      double payment) throws InvalidPaymentException {

    if (payment <= 0) {
      throw new InvalidPaymentException(
          "Payment must be greater than zero!");
    }

    double remaining = fee - paid;

    if (payment > remaining) {
      throw new InvalidPaymentException(
          "Payment cannot be greater than outstanding fee!");
    }

    return paid + payment;
  }

  // Method to display receipt
  public static void displayReceipt(
      String id, String name, double fee,
      double paid, double balance) {

    System.out.println("\n===== PAYMENT RECEIPT =====");

    System.out.println("Student ID: " + id);
    System.out.println("Student Name: " + name);
    System.out.println("Course Fee: " + fee);
    System.out.println("Total Paid: " + paid);
    System.out.println("Remaining Balance: " + balance);

    if (paid == fee) {
      System.out.println("Payment Status: Paid");
    } else if (paid > 0) {
      System.out.println("Payment Status: Partially Paid");
    } else {
      System.out.println("Payment Status: Pending");
    }

    System.out.println("===========================");
  }

  // Main method
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    // Student details
    System.out.print("Enter Student ID: ");
    String id = sc.nextLine().trim();

    while (id.isEmpty()) {
      System.out.println("Student ID cannot be blank!");
      System.out.print("Enter Student ID: ");
      id = sc.nextLine().trim();
    }

    System.out.print("Enter Student Name: ");
    String name = sc.nextLine().trim();

    while (name.isEmpty()) {
      System.out.println("Student name cannot be blank!");
      System.out.print("Enter Student Name: ");
      name = sc.nextLine().trim();
    }

    // Course fee
    double fee = validateAmount(
        sc, "Enter Course Fee: ");

    while (fee <= 0) {
      System.out.println("Course fee must be greater than zero!");
      fee = validateAmount(sc, "Enter Course Fee: ");
    }

    double totalPaid = 0;
    String choice;

    // Multiple installment payments
    do {

      double payment = validateAmount(
          sc, "Enter Amount to Pay: ");

      try {

        totalPaid = calculatePayment(
            fee, totalPaid, payment);

        System.out.println("Payment successful!");

        double balance = fee - totalPaid;

        displayReceipt(
            id, name, fee, totalPaid, balance);

        if (balance == 0) {
          System.out.println("All fees paid successfully!");
          break;
        }

        System.out.print(
            "Do you want to pay another installment? (yes/no): ");

        choice = sc.nextLine().trim();

        while (!choice.equalsIgnoreCase("yes")
            && !choice.equalsIgnoreCase("no")) {

          System.out.println("Please enter yes or no.");
          System.out.print(
              "Do you want to pay another installment? (yes/no): ");

          choice = sc.nextLine().trim();
        }

      } catch (InvalidPaymentException e) {

        System.out.println("Payment Failed: " + e.getMessage());
        System.out.println("Please try again.");

        choice = "yes";
      }

    } while (choice.equalsIgnoreCase("yes"));

    System.out.println("\nThank you for using Fee Management System!");

    sc.close();
  }
}
