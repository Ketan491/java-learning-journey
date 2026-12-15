package model;

import java.math.BigDecimal;

public class FeeReport {
    private final int studentId;
    private final String studentName;
    private final BigDecimal totalPaid;
    private final BigDecimal outstandingBalance;

    public FeeReport(int studentId, String studentName, BigDecimal totalPaid, BigDecimal outstandingBalance) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.totalPaid = totalPaid;
        this.outstandingBalance = outstandingBalance;
    }

    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public BigDecimal getTotalPaid() { return totalPaid; }
    public BigDecimal getOutstandingBalance() { return outstandingBalance; }
}
