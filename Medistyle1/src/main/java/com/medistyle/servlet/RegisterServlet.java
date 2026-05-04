package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        String u = req.getParameter("username");
        String p = req.getParameter("password");

        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "insert into users(username,password) values(?,?)"
            );

            ps.setString(1, u);
            ps.setString(2, p);
            ps.executeUpdate();

            // ✅ REDIRECT WITH MESSAGE
            res.sendRedirect(req.getContextPath() + "/login.html?msg=success");

        } catch(Exception e){
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();
            out.println("<h2>ERROR OCCURRED:</h2>");
            out.println("<pre>");
            e.printStackTrace(out);
            out.println("</pre>");
        }
    }
}