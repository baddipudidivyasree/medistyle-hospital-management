package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/view")
public class ViewServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html; charset=UTF-8");
        PrintWriter out = res.getWriter();

        out.println("<html><head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Appointments</title>");

        // DARK THEME
        out.println("<style>");
        out.println("body { margin:0; font-family:'Segoe UI', Arial; background: linear-gradient(135deg, #0f172a, #1e293b, #020617); color:#e2e8f0; text-align:center; }");
        out.println("h2 { color:#38bdf8; margin-top:30px; }");
        out.println("table { margin:40px auto; border-collapse: collapse; width:80%; background: rgba(255,255,255,0.05); backdrop-filter: blur(10px); border-radius:10px; overflow:hidden; box-shadow:0 10px 30px rgba(0,0,0,0.6); }");
        out.println("th, td { padding: 12px; border-bottom:1px solid rgba(255,255,255,0.1); }");
        out.println("th { background: linear-gradient(90deg, #38bdf8, #6366f1); color:white; }");
        out.println("tr:hover { background: rgba(255,255,255,0.08); }");
        out.println("a { color:#38bdf8; text-decoration:none; font-weight:bold; }");
        out.println("</style>");

        out.println("</head><body>");

        out.println("<h2>🏥 Appointments List</h2>");

        try {
            Connection c = DBConnection.getConnection();

            // 🔥 GET LOGGED-IN USER
            HttpSession session = req.getSession();
            String user = (String) session.getAttribute("user");

            if (user == null) {
                out.println("<p>Please login first</p>");
                out.println("<a href='login.html'>Login</a>");
                return;
            }

            // 🔥 FILTER BY USER
            PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM appointments WHERE username=?"
            );
            ps.setString(1, user);

            ResultSet rs = ps.executeQuery();

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>#</th>"); // serial number
            out.println("<th>👤 Patient</th>");
            out.println("<th>👨‍⚕️ Doctor</th>");
            out.println("<th>📅 Date</th>");
            out.println("<th>💰 Amount</th>");
            out.println("</tr>");

            int count = 1; // 🔥 serial counter

            while (rs.next()) {

                out.println("<tr>");
                out.println("<td>" + count++ + "</td>"); // 🔥 1,2,3 instead of DB id
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("doctor") + "</td>");
                out.println("<td>" + rs.getString("date") + "</td>");
                out.println("<td style='color:#22c55e; font-weight:bold;'>₹200 Paid</td>");
                out.println("</tr>");
            }

            out.println("</table>");

        } catch(Exception e){
            out.println("<p style='color:red;'>Error loading appointments</p>");
            e.printStackTrace();
        }

        out.println("<br><br>");
        out.println("<a href='dashboard.html'>⬅ Back to Dashboard</a>");

        out.println("</body></html>");
    }
}