package com.shoppingkart.servlet.employee;

import com.shoppingkart.service.EmployeeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Handles employee registration (POST from Employeereg.jsp).
 */
@WebServlet("/employee/register")
public class EmployeeRegisterServlet extends HttpServlet {

    private final EmployeeService employeeService = new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name        = req.getParameter("name");
        String mobno       = req.getParameter("mob");
        String designation = req.getParameter("designation");
        String salary      = req.getParameter("sal");
        String email       = req.getParameter("email");
        String password    = req.getParameter("pass");

        boolean success = employeeService.registerEmployee(name, mobno, designation, salary, email, password);

        if (success) {
            req.setAttribute("message", "Employee registered successfully!");
            req.getRequestDispatcher("/employee-register-success.jsp")
               .forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "Registration failed. Please check your details.");
            req.getRequestDispatcher("/employee-register.jsp")
               .forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/employee-register.jsp").forward(req, resp);
    }
}
