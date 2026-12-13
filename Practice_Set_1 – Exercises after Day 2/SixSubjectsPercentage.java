public class SixSubjectsPercentage {
  public static void main(String args[]) {
    double subject1 = 85;
    double subject2 = 90;
    double subject3 = 78;
    double subject4 = 92;
    double subject5 = 88;
    double subject6 = 95;

    double totalMarks = subject1 + subject2 + subject3 + subject4 + subject5 + subject6;
    double percentage = (totalMarks / 600) * 100;

    System.out.println("Total Marks: " + totalMarks);
    System.out.println("Percentage: " + percentage + "%");
  }
}
