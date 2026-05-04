package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/deleteAccount")
public class DeleteAccountServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        HttpSession session = req.getSession();
        String user = (String) session.getAttribute("user");

        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "DELETE FROM users WHERE username=?"
            );

            ps.setString(1, user);
            ps.executeUpdate();

            session.invalidate();
            res.sendRedirect("register.html");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}