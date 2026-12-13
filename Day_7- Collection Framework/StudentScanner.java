import java.util.Scanner;

public class StudentScanner {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your Full Name:- ");
    String name = sc.nextLine();
    System.out.println("Enter your Roll Number:- ");
    int rollNo = sc.nextInt();
    System.out.println("Enter your Marks:- ");
    double Marks = sc.nextDouble();
    System.out.println("Full Name :-" + name);
    System.out.println("Roll Number :-" + rollNo);
    System.out.println("Marks :- " + Marks);

  }
}
