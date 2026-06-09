package com.shoppingkart.servlet.employee;

import com.shoppingkart.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Serves the employee dashboard — protected by session check.
 */
@WebServlet("/employee/dashboard")
public class EmployeeDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInEmployee") == null) {
            resp.sendRedirect(req.getContextPath() + "/employee/login");
            return;
        }

        Employee employee = (Employee) session.getAttribute("loggedInEmployee");
        req.setAttribute("employee", employee);
        req.getRequestDispatcher("/employee-dashboard.jsp").forward(req, resp);
    }
}
