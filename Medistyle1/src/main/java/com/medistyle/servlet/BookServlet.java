package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/book")
public class BookServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html; charset=UTF-8");
        res.setCharacterEncoding("UTF-8");

        String name = req.getParameter("name");
        String doctor = req.getParameter("doctor");
        String date = req.getParameter("date");
        String payment = req.getParameter("payment");

        // 🔥 GET LOGGED-IN USER
        HttpSession session = req.getSession();
        String username = (String) session.getAttribute("user");

        // ✅ VALIDATION
        if (name == null || name.trim().isEmpty() ||
            doctor == null || doctor.trim().isEmpty() ||
            date == null || date.trim().isEmpty() ||
            username == null) {

            PrintWriter out = res.getWriter();
            out.println("<html><head><meta charset='UTF-8'></head><body style='text-align:center;'>");
            out.println("<h3 style='color:red;'>⚠️ Invalid session or missing data!</h3>");
            out.println("<a href='login.html'>🔐 Login Again</a>");
            out.println("</body></html>");
            return;
        }

        if (payment == null) {
            payment = "Paid";
        }

        try {
            Connection c = DBConnection.getConnection();

            // ✅ INSERT WITH USERNAME
            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO appointments(name, doctor, date, payment, username) VALUES(?,?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, doctor);
            ps.setString(3, date);
            ps.setString(4, payment);
            ps.setString(5, username); // 🔥 important

            ps.executeUpdate();

            PrintWriter out = res.getWriter();

            out.println("<html>");
            out.println("<head><meta charset='UTF-8'></head>");
            out.println("<body style='text-align:center; font-family:Arial;'>");

            out.println("<h2 style='color:green;'>✅ Payment Successful!</h2>");
            out.println("<h3>📅 Appointment Booked Successfully</h3>");

            out.println("<script>");
            out.println("setTimeout(function(){ window.location='dashboard.html'; }, 2000);");
            out.println("</script>");

            out.println("</body></html>");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}