package com.moviebooking;

import java.io.*;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;


public class MovieServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> movies = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM movies");
            while (rs.next()) {
                String[] m = {
                    String.valueOf(rs.getInt("id")),
                    rs.getString("title"),
                    rs.getString("showtime")
                };
                movies.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("movies", movies);
        RequestDispatcher rd = request.getRequestDispatcher("movies.jsp");
        rd.forward(request, response);
    }
}
