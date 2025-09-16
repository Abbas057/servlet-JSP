package com.example.jsphelloworld.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.io.InputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StudentDAO {

    private static final Logger logger = LoggerFactory.getLogger(StudentDAO.class);

    private String jdbcUrl;
    private String jdbcUser;
    private String jdbcPassword;
    private String jdbcDriver;

    public StudentDAO() {
        try {
            Properties props = new Properties();
            InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
            props.load(input);

            jdbcUrl = props.getProperty("db.url");
            jdbcUser = props.getProperty("db.username");
            jdbcPassword = props.getProperty("db.password");
            jdbcDriver = props.getProperty("db.driver");

            Class.forName(jdbcDriver);

            logger.info("Database configuration loaded successfully");

        } catch (Exception e) {
            logger.error("Failed to initialize DB config", e);
            throw new RuntimeException("Failed to load DB config", e);
        }
    }

    // ✅ Fetch all students
    public List<String> getAllStudents() {
        List<String> students = new ArrayList<>();
        String sql = "SELECT id, name FROM students ORDER BY id";

        try (Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                students.add("ID: " + id + ", Name: " + name);
            }

            logger.debug("Fetched {} students from DB", students.size());

        } catch (SQLException e) {
            logger.error("Error fetching students", e);
        }
        return students;
    }

    // ✅ Insert a new student
    public void addStudent(int id, String name) {
        String sql = "INSERT INTO students (id, name) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
                PreparedStatement ps = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.executeUpdate();
            conn.commit();
            logger.info("Student inserted successfully: ID={}, Name={}", id, name);

        } catch (SQLException e) {
            logger.error("Error inserting student: ID={}, Name={}", id, name, e);
        }
    }
}
