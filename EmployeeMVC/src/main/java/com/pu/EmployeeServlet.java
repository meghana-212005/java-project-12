package com.pu;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Employee employee = new Employee();

        employee.setId(Integer.parseInt(request.getParameter("id")));
        employee.setFirstName(request.getParameter("firstName"));
        employee.setLastName(request.getParameter("lastName"));
        employee.setUsername(request.getParameter("username"));
        employee.setPassword(request.getParameter("password"));
        employee.setAddress(request.getParameter("address"));
        employee.setContact(request.getParameter("contact"));

        EmployeeDAO dao = new EmployeeDAO();

        try {
            int status = dao.registerEmployee(employee);

            if (status > 0) {
                request.setAttribute("msg", "You are successfully registered");
                RequestDispatcher rd = request.getRequestDispatcher("employeedetail.jsp");
                rd.forward(request, response);
            } else {
                response.getWriter().println("Registration Failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}