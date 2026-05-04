package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));

        try {
            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                "delete from appointments where id=?"
            );
            ps.setInt(1,id);
            ps.executeUpdate();

            res.sendRedirect("view");
        } catch(Exception e){ e.printStackTrace(); }
    }
}