package com.shoppingkart.servlet.employee;

import com.shoppingkart.model.Employee;
import com.shoppingkart.service.EmployeeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Handles employee forgot-password flow.
 * Step 1: verify mobile number → /employee/forgot
 * Step 2: set new password     → /employee/reset-password
 */
@WebServlet(urlPatterns = {"/employee/forgot", "/employee/reset-password"})
public class EmployeeForgotPasswordServlet extends HttpServlet {

    private final EmployeeService employeeService = new EmployeeService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getServletPath();

        if ("/employee/forgot".equals(action)) {
            handleForgot(req, resp);
        } else if ("/employee/reset-password".equals(action)) {
            handleReset(req, resp);
        }
    }

    private void handleForgot(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String mobno = req.getParameter("mob");
        Employee employee = employeeService.findEmployeeByMobno(mobno);

        if (employee != null) {
            req.getSession(true).setAttribute("empResetMobno", mobno);
            req.getRequestDispatcher("/employee-update-password.jsp")
               .forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "No employee account found with that mobile number.");
            req.getRequestDispatcher("/employee-forgot.jsp")
               .forward(req, resp);
        }
    }

    private void handleReset(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String mobno    = (String) req.getSession().getAttribute("empResetMobno");
        String password = req.getParameter("pass");

        boolean success = employeeService.resetPassword(mobno, password);

        if (success) {
            req.getSession().removeAttribute("empResetMobno");
            req.setAttribute("message", "Password updated successfully!");
            req.getRequestDispatcher("/employee-reset-success.jsp")
               .forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "Could not update password. Please try again.");
            req.getRequestDispatcher("/employee-update-password.jsp")
               .forward(req, resp);
        }
    }
}
