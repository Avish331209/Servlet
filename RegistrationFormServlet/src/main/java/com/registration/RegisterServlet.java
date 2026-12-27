package com.registration;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override 
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword =
                request.getParameter("confirmPassword");

        PrintWriter out = response.getWriter();

        if (name == null || name.trim().isEmpty()
                || email == null
                || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
                || phone == null
                || !phone.matches("[0-9]{10}")
                || password == null
                || password.length() < 8
                || !password.equals(confirmPassword)) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("<h2>Invalid registration details</h2>");
            out.println("<a href='registration.html'>Go Back</a>");
            return;
        }

        out.println("<html>");
        out.println("<body style='text-align:center;'>");
        out.println("<h2 style='color:green;'>"
                + "Registration Validation Successful!"
                + "</h2>");
        out.println("<a href='registration.html'>"
                + "Back to Registration</a>");
        out.println("</body>");
        out.println("</html>");
    }

}
