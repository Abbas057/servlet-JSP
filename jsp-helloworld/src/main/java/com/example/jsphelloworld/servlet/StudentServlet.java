package com.example.jsphelloworld.servlet;

import com.example.jsphelloworld.dao.StudentDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StudentServlet extends HttpServlet {

    private static final Logger logger = LoggerFactory.getLogger(StudentServlet.class);
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        logger.info("Received GET request for student list");

        List<String> students = studentDAO.getAllStudents();
        req.setAttribute("students", students);

        logger.debug("Forwarding {} students to students.jsp", students.size());

        // forward to JSP page
        RequestDispatcher dispatcher = req.getRequestDispatcher("/students.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        logger.info("Received POST request to add student");

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");

            studentDAO.addStudent(id, name);

            logger.info("Student added via POST: ID={}, Name={}", id, name);

            // ✅ Redirect back to student list after insert
            resp.sendRedirect("students");

        } catch (Exception e) {
            logger.error("Error while adding student", e);
            throw new ServletException(e);
        }
    }
}
