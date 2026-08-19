package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/reverse")
public class ReverseServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String text = request.getParameter("text");

        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse += text.charAt(i);
        }

        // Database এ save
        String sql = "INSERT INTO reverse_records " +
                "(name, original_string, reversed_string) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, text);
            ps.setString(3, reverse);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Reverse Result</title></head>");
        out.println("<body>");

        out.println("<h2>Reverse Result</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Original String: " + text + "</p>");
        out.println("<p>Reversed String: " + reverse + "</p>");

        out.println("<p><b>Saved to Database Successfully!</b></p>");

        out.println("<br>");
        out.println("<a href='index.html'>Back</a>");

        out.println("</body>");
        out.println("</html>");
    }
}