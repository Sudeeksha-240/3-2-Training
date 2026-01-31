package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {

        ServletContext context = getServletContext();
        ArrayList<Product> prodList = new ArrayList<>();

        prodList.add(new Product(1, "Pen", 10.0));
        context.setAttribute("data", prodList);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        ServletContext context = getServletContext();
        @SuppressWarnings("unchecked")
        ArrayList<Product> prodList =
                (ArrayList<Product>) context.getAttribute("data");

        if (prodList == null || prodList.isEmpty()) {
            out.println("No products available");
            return;
        }

        for (Product p : prodList) {
            out.println(
                p.getId() + " : " +
                p.getName() + " : " +
                p.getPrice() + "<br>"
            );
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        ServletContext context = getServletContext();
        @SuppressWarnings("unchecked")
        ArrayList<Product> prodList =
                (ArrayList<Product>) context.getAttribute("data");

        if (prodList == null) {
            prodList = new ArrayList<>();
        }

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));

        prodList.add(new Product(id, name, price));
        context.setAttribute("data", prodList);

        out.println("Product added successfully");
    }
}