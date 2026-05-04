package com.medistyle.servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import com.medistyle.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html; charset=UTF-8");

        HttpSession session = req.getSession();
        String oldUser = (String) session.getAttribute("user");

        String newUser = req.getParameter("username");
        String newPass = req.getParameter("password");

        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "UPDATE users SET username=?, password=? WHERE username=?"
            );

            ps.setString(1, newUser);
            ps.setString(2, newPass);
            ps.setString(3, oldUser);

            int rows = ps.executeUpdate();

            PrintWriter out = res.getWriter();

            out.println("<html><body style='text-align:center;'>");

            if(rows > 0){
                // update session also
                session.setAttribute("user", newUser);

                out.println("<h2 style='color:green;'>✅ Profile Updated Successfully!</h2>");

                out.println("<script>");
                out.println("setTimeout(function(){ window.location='dashboard.html'; }, 2000);");
                out.println("</script>");
            } else {
                out.println("<h3 style='color:red;'>❌ Update Failed</h3>");
            }

            out.println("</body></html>");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}