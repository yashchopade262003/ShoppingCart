package com.shoppingkart.servlet.employee;

import com.shoppingkart.model.Employee;
import com.shoppingkart.service.EmployeeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Handles employee login (POST from EmployeeLogin.jsp).
 */
@WebServlet("/employee/login")
public class EmployeeLoginServlet extends HttpServlet {

    private final EmployeeService employeeService = new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name     = req.getParameter("name");
        String password = req.getParameter("pass");

        Employee employee = employeeService.login(name, password);

        if (employee != null) {
            HttpSession session = req.getSession(true);
            session.setAttribute("loggedInEmployee", employee);
            session.setAttribute("employeeName", employee.getName());
            resp.sendRedirect(req.getContextPath() + "/employee/dashboard");
        } else {
            req.setAttribute("errorMessage", "Invalid credentials. Please try again.");
            req.getRequestDispatcher("/employee-login.jsp")
               .forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/employee-login.jsp").forward(req, resp);
    }
}
