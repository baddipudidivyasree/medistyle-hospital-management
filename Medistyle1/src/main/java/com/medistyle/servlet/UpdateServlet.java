package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/update")
public class UpdateServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html; charset=UTF-8");

        String idStr = req.getParameter("id");
        String date = req.getParameter("date");

        // ✅ VALIDATION
        if (idStr == null || idStr.trim().isEmpty() ||
            date == null || date.trim().isEmpty()) {

            PrintWriter out = res.getWriter();
            out.println("<h3 style='color:red;'>⚠️ All fields are required!</h3>");
            out.println("<a href='update.html'>⬅ Go Back</a>");
            return;
        }

        int id = Integer.parseInt(idStr);

        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "UPDATE appointments SET date=? WHERE id=?"
            );

            ps.setString(1, date);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            PrintWriter out = res.getWriter();

            out.println("<html><head><meta charset='UTF-8'></head>");
            out.println("<body style='text-align:center; font-family:Arial;'>");

            if (rows > 0) {
                // ✅ SUCCESS MESSAGE
                out.println("<h2 style='color:green;'>✅ Updated Successfully!</h2>");

                // ✅ AUTO REDIRECT
                out.println("<script>");
                out.println("setTimeout(function(){ window.location='dashboard.html'; }, 2000);");
                out.println("</script>");

            } else {
                out.println("<h3 style='color:red;'>❌ Invalid Appointment ID</h3>");
                out.println("<a href='update.html'>⬅ Try Again</a>");
            }

            out.println("</body></html>");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}