package application;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;

public class DBHelper {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/Final_Exam_Fall2025_SwapnilPatel";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Admin123";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        }
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static boolean saveApplication(
            String fullName,
            String contact,
            String address,
            String email,
            String gender,
            String education,
            LocalDate applicationDate,
            LocalDate dateAvailable,
            String desiredPosition,
            String legallyAuthorized,
            String relativesInCompany,
            BigDecimal salary
    ) {
        Connection conn = null;
        PreparedStatement psApplicant = null;
        PreparedStatement psApplication = null;
        ResultSet generatedKeys = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            String applicantSql =
                    "INSERT INTO ApplicantTable_Fall2025 " +
                    "(full_name, contact_no, address, email, gender, highest_education, legally_authorized, relatives_in_company) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            psApplicant = conn.prepareStatement(applicantSql, Statement.RETURN_GENERATED_KEYS);
            psApplicant.setString(1, fullName);
            psApplicant.setString(2, contact);
            psApplicant.setString(3, address);
            psApplicant.setString(4, email);
            psApplicant.setString(5, gender);
            psApplicant.setString(6, education);
            psApplicant.setString(7, legallyAuthorized);
            psApplicant.setString(8, relativesInCompany);

            int affectedRows = psApplicant.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Applicant insert failed.");
            }

            generatedKeys = psApplicant.getGeneratedKeys();
            int applicantId;
            if (generatedKeys.next()) {
                applicantId = generatedKeys.getInt(1);
            } else {
                throw new SQLException("Applicant ID not retrieved.");
            }

            String applicationSql =
                    "INSERT INTO EmploymentApplication_Fall2025 " +
                    "(applicant_id, application_date, date_available, desired_position, expected_salary) " +
                    "VALUES (?, ?, ?, ?, ?)";

            psApplication = conn.prepareStatement(applicationSql);
            psApplication.setInt(1, applicantId);
            psApplication.setDate(2, Date.valueOf(applicationDate));
            psApplication.setDate(3, Date.valueOf(dateAvailable));
            psApplication.setString(4, desiredPosition);
            psApplication.setBigDecimal(5, salary);

            psApplication.executeUpdate();

            conn.commit();
            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException e) { e.printStackTrace(); }
            }
            return false;

        } finally {
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (psApplication != null) psApplication.close();
                if (psApplicant != null) psApplicant.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
