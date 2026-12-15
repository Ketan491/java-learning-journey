package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.FeeReport;
import model.ModeCollection;
import util.DBConnection;

public class FeeReportDAO {
    private static final String REPORT_SELECT =
            "SELECT s.student_id, s.full_name, "
                    + "COALESCE(SUM(fp.amount), 0.00) AS total_paid, "
                    + "GREATEST(c.course_fee - COALESCE(SUM(fp.amount), 0.00), 0.00) AS outstanding_balance "
                    + "FROM students s "
                    + "JOIN courses c ON c.course_id = s.course_id "
                    + "LEFT JOIN fee_payments fp ON fp.student_id = s.student_id ";

    public List<FeeReport> getAllStudentReports() throws SQLException {
        String sql = REPORT_SELECT + "GROUP BY s.student_id, s.full_name, c.course_fee ORDER BY s.student_id";
        List<FeeReport> reports = new ArrayList<FeeReport>();
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                reports.add(readReport(results));
            }
        }
        return reports;
    }

    public List<ModeCollection> getCollectionByMode() throws SQLException {
        String sql = "SELECT payment_mode, SUM(amount) AS total_collection "
                + "FROM fee_payments GROUP BY payment_mode ORDER BY payment_mode";
        List<ModeCollection> collections = new ArrayList<ModeCollection>();
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                collections.add(new ModeCollection(results.getString("payment_mode"),
                        results.getBigDecimal("total_collection")));
            }
        }
        return collections;
    }

    public FeeReport searchStudentReport(int studentId) throws SQLException {
        String sql = REPORT_SELECT + "WHERE s.student_id = ? "
                + "GROUP BY s.student_id, s.full_name, c.course_fee";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    return readReport(results);
                }
            }
        }
        return null;
    }

    private FeeReport readReport(ResultSet results) throws SQLException {
        return new FeeReport(results.getInt("student_id"), results.getString("full_name"),
                results.getBigDecimal("total_paid"), results.getBigDecimal("outstanding_balance"));
    }
}
