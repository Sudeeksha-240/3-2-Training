package com.demo;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/HobbyServlet")
public class HobbyServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

      
        String[] hobbies = request.getParameterValues("hobby");

        out.println("Selected Hobbies");

        if (hobbies != null) {
            for (String hobby : hobbies) {
                out.println(hobby);
            }
        } else {
            out.println("No hobby selected");
        }
    }
}