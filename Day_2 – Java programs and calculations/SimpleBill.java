public class SimpleBill {
  public static void main(String[] args) {
    double ItemPrice = 200;
    int quantity = 10;
    double subtotal = ItemPrice * quantity;
    double taxrate = (18 / 100);
    double taxamount = subtotal * taxrate;
    double finalbill = subtotal + taxamount;

    System.out.println("ItemPrice is = " + ItemPrice);
    System.out.println("Quantity is = " + quantity);
    System.out.println("Subtotal is = " + subtotal);
    System.out.println("TaxAmount is = " + taxamount);
    System.out.println("FinalBill is = " + finalbill);
  }

}
