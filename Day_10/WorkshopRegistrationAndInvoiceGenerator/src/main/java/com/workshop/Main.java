package com.workshop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    String choice = "Y";

    while (choice.equalsIgnoreCase("Y")) {

      System.out.println("\n===== WORKSHOP REGISTRATION =====");

      // Participant name
      System.out.print("Enter Participant Name: ");
      String name = sc.nextLine().trim();

      if (name.isEmpty()) {
        System.out.println("Invalid Name!");
        continue;
      }

      // Seat count
      System.out.print("Enter Number of Seats: ");
      int seats;

      try {
        seats = Integer.parseInt(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("Invalid Seat Count!");
        continue;
      }

      if (seats < 1 || seats > 20) {
        System.out.println("Seats must be between 1 and 20!");
        continue;
      }

      // Ticket category
      System.out.println("1. Student - Rs.1200");
      System.out.println("2. Professional - Rs.2000");

      System.out.print("Enter Category: ");
      int category;

      try {
        category = Integer.parseInt(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("Invalid Category!");
        continue;
      }

      if (category != 1 && category != 2) {
        System.out.println("Invalid Category!");
        continue;
      }

      // Early bird
      System.out.print("Early Bird? (Y/N): ");
      String early = sc.nextLine().trim();

      if (!early.equalsIgnoreCase("Y") &&
          !early.equalsIgnoreCase("N")) {

        System.out.println("Invalid Y/N Value!");
        continue;
      }

      // Ticket price and category name
      BigDecimal price;
      String categoryName;

      if (category == 1) {
        price = new BigDecimal("1200");
        categoryName = "Student";
      } else {
        price = new BigDecimal("2000");
        categoryName = "Professional";
      }

      // Subtotal
      BigDecimal subtotal = price.multiply(
          BigDecimal.valueOf(seats));

      // Early bird discount
      BigDecimal earlyDiscount = BigDecimal.ZERO;

      if (early.equalsIgnoreCase("Y")) {
        earlyDiscount = subtotal.multiply(
            new BigDecimal("0.10"));
      }

      // Amount after early discount
      BigDecimal amountAfterEarly = subtotal.subtract(earlyDiscount);

      // Group discount
      BigDecimal groupDiscount = BigDecimal.ZERO;

      if (seats >= 5) {
        groupDiscount = amountAfterEarly.multiply(
            new BigDecimal("0.05"));
      }

      // Taxable amount
      BigDecimal taxableAmount = amountAfterEarly.subtract(groupDiscount);

      // GST
      BigDecimal gst = taxableAmount.multiply(
          new BigDecimal("0.18"));

      // Final amount
      BigDecimal finalAmount = taxableAmount.add(gst);

      // Round monetary values
      subtotal = round(subtotal);
      earlyDiscount = round(earlyDiscount);
      groupDiscount = round(groupDiscount);
      taxableAmount = round(taxableAmount);
      gst = round(gst);
      finalAmount = round(finalAmount);

      // Print invoice
      System.out.println("\n===== WORKSHOP INVOICE =====");

      System.out.println("Name: " + name);
      System.out.println("Category: " + categoryName);
      System.out.println("Seats: " + seats);

      System.out.println("Subtotal: Rs." + subtotal);
      System.out.println("Early Discount: Rs." + earlyDiscount);
      System.out.println("Group Discount: Rs." + groupDiscount);
      System.out.println("Taxable Amount: Rs." + taxableAmount);
      System.out.println("GST (18%): Rs." + gst);

      System.out.println("-----------------------------");
      System.out.println("Final Amount: Rs." + finalAmount);

      // Save into MySQL
      String sql = "INSERT INTO registrations " +
          "(participant_name, ticket_category, seats, " +
          "early_bird, subtotal, early_discount, " +
          "group_discount, taxable_amount, gst, final_amount) " +
          "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

      try (Connection con = DBConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, name);
        ps.setString(2, categoryName);
        ps.setInt(3, seats);
        ps.setString(4, early.toUpperCase());
        ps.setBigDecimal(5, subtotal);
        ps.setBigDecimal(6, earlyDiscount);
        ps.setBigDecimal(7, groupDiscount);
        ps.setBigDecimal(8, taxableAmount);
        ps.setBigDecimal(9, gst);
        ps.setBigDecimal(10, finalAmount);

        ps.executeUpdate();

        System.out.println("\nRegistration saved successfully!");

      } catch (SQLException e) {
        System.out.println("Database Error: " + e.getMessage());
      }

      System.out.print("\nAnother Registration? (Y/N): ");
      choice = sc.nextLine().trim();
    }

    System.out.println("\nThank you!");

    sc.close();
  }

  public static BigDecimal round(BigDecimal amount) {
    return amount.setScale(2, RoundingMode.HALF_UP);
  }
}
