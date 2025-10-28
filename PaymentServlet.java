package com.moviebooking;

import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

public class PaymentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String name = req.getParameter("name");
        String card = req.getParameter("card");
        req.setAttribute("name", name);
        req.getRequestDispatcher("success.jsp").forward(req, res);
    }
}
