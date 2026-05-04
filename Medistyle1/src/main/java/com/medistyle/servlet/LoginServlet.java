package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html; charset=UTF-8");

        String u = req.getParameter("username");
        String p = req.getParameter("password");

        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );

            ps.setString(1, u);
            ps.setString(2, p);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // ✅ SESSION
                HttpSession session = req.getSession();
                session.setAttribute("user", u);

                res.sendRedirect("dashboard.html");

            } else {

                PrintWriter out = res.getWriter();

                out.println("<html>");
                out.println("<head><meta charset='UTF-8'><title>Login Error</title></head>");
                out.println("<body style='text-align:center; font-family:Arial; background:#eef2f3;'>");

                out.println("<h2 style='color:red;'>❌ Invalid Username or Password</h2>");
                out.println("<p>Please try again.</p>");
                out.println("<a href='login.html'>⬅ Go Back</a>");

                out.println("</body></html>");
            }

            // ✅ CLOSE (good practice)
            rs.close();
            ps.close();
            c.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}