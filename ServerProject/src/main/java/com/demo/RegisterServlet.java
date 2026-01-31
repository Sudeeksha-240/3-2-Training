package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public RegisterServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // set content type
        response.setContentType("text/html");

        // CORRECT writer line
        PrintWriter out = response.getWriter();

        // get request parameters
        String name = request.getParameter("name");
        String pwd = request.getParameter("pwd");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        // print response
        out.println("<html><body>");
        out.println("<h2>Registration Details</h2>");
        out.println("Name : " + name + "<br>");
        out.println("Password : " + pwd + "<br>");
        out.println("Email : " + email + "<br>");
        out.println("Phone : " + phone + "<br>");
        out.println("Address : " + address + "<br>");
        out.println("</body></html>");
    }
}