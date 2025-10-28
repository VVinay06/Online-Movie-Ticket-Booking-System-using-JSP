package com.moviebooking;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class BookTicketServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String movieId = req.getParameter("movieId");
        String seats = req.getParameter("seats");

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO bookings(movie_id, seats) VALUES(?,?)");
            ps.setString(1, movieId);
            ps.setString(2, seats);
            ps.executeUpdate();
            req.setAttribute("amount", Integer.parseInt(seats) * 150);
            req.getRequestDispatcher("payment.jsp").forward(req, res);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
