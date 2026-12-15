import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import dao.FeeReportDAO;
import model.FeeReport;
import model.ModeCollection;

public class FeeReportMain {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final FeeReportDAO DAO = new FeeReportDAO();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            String choice = INPUT.nextLine().trim();
            try {
                if (choice.equals("1")) {
                    showStudentReport();
                } else if (choice.equals("2")) {
                    showCollectionByMode();
                } else if (choice.equals("3")) {
                    searchStudentReport();
                } else if (choice.equals("4")) {
                    running = false;
                } else {
                    System.out.println("Choose an option from 1 to 4.");
                }
            } catch (SQLException e) {
                System.out.println("A database error occurred: " + e.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }

    private static void showMenu() {
        System.out.println("\n--- JDBC FEE COLLECTION REPORT ---");
        System.out.println("1. Student-wise Fee Report");
        System.out.println("2. Payment Mode Collection Report");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private static void showStudentReport() throws SQLException {
        List<FeeReport> reports = DAO.getAllStudentReports();
        System.out.println("\nSTUDENT FEE REPORT");
        printHeader();
        for (FeeReport report : reports) {
            printReport(report);
        }
        if (reports.isEmpty()) {
            System.out.println("No students found.");
        }
    }

    private static void showCollectionByMode() throws SQLException {
        List<ModeCollection> collections = DAO.getCollectionByMode();
        System.out.println("\nPAYMENT MODE COLLECTION REPORT");
        System.out.printf("%-22s %15s%n", "Payment Mode", "Total Collection");
        System.out.println("----------------------------------------");
        for (ModeCollection collection : collections) {
            System.out.printf("%-22s %15.2f%n", collection.getPaymentMode(), collection.getTotalCollection());
        }
        if (collections.isEmpty()) {
            System.out.println("No payments found.");
        }
    }

    private static void searchStudentReport() throws SQLException {
        System.out.print("Enter Student ID: ");
        String value = INPUT.nextLine().trim();
        int studentId;
        try {
            studentId = Integer.parseInt(value);
            if (studentId <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Enter a positive whole number for the student ID.");
            return;
        }
        FeeReport report = DAO.searchStudentReport(studentId);
        System.out.println("\nSEARCH STUDENT FEE REPORT");
        if (report == null) {
            System.out.println("Student ID " + studentId + " was not found.");
            return;
        }
        printHeader();
        printReport(report);
    }

    private static void printHeader() {
        System.out.printf("%-12s %-24s %14s %18s%n", "Student ID", "Student Name", "Total Paid", "Outstanding");
        System.out.println("-----------------------------------------------------------------------");
    }

    private static void printReport(FeeReport report) {
        System.out.printf("%-12d %-24s %14.2f %18.2f%n", report.getStudentId(), report.getStudentName(),
                report.getTotalPaid(), report.getOutstandingBalance());
    }
}
