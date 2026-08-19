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
import java.sql.ResultSet;

@WebServlet("/view")
public class ViewResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Results</title>");

        out.println("<style>");
        out.println("body { font-family: Arial; text-align:center; }");
        out.println("table { margin:auto; border-collapse:collapse; width:80%; }");
        out.println("th, td { border:1px solid black; padding:10px; }");
        out.println("th { background:#333; color:white; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<h1>All Calculation Results</h1>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Number 1</th>");
        out.println("<th>Number 2</th>");
        out.println("<th>Operation</th>");
        out.println("<th>Result</th>");
        out.println("</tr>");

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM calculation_records ORDER BY id DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                out.println("<tr>");

                out.println("<td>" + rs.getInt("id") + "</td>");

                out.println("<td>" + rs.getString("name") + "</td>");

                out.println("<td>" + rs.getInt("num1") + "</td>");

                out.println("<td>" + rs.getInt("num2") + "</td>");

                out.println("<td>" + rs.getString("operation") + "</td>");

                out.println("<td>" + rs.getInt("result") + "</td>");

                out.println("</tr>");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            out.println("<tr>");
            out.println("<td colspan='6'>");
            out.println("Database Error: " + e.getMessage());
            out.println("</td>");
            out.println("</tr>");

            e.printStackTrace();
        }

        out.println("</table>");

        out.println("<br><br>");

        out.println("<a href='index.html'>");
        out.println("<button>Back to Calculator</button>");
        out.println("</a>");

        out.println("</body>");
        out.println("</html>");
    }
}