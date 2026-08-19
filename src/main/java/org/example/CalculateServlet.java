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

@WebServlet("/calculate")
public class CalculateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        int num1 = Integer.parseInt(request.getParameter("num1"));
        int num2 = Integer.parseInt(request.getParameter("num2"));
        String operation = request.getParameter("operation");

        int result = 0;
        String operationName = "";

        if ("add".equals(operation)) {

            result = num1 + num2;
            operationName = "Addition";

        } else if ("subtract".equals(operation)) {

            result = num1 - num2;
            operationName = "Subtraction";

        } else if ("multiply".equals(operation)) {

            result = num1 * num2;
            operationName = "Multiplication";
        }

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO calculation_records " +
                    "(name, num1, num2, operation, result) " +
                    "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, num1);
            ps.setInt(3, num2);
            ps.setString(4, operationName);
            ps.setInt(5, result);

            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Result</title>");
        out.println("</head>");
        out.println("<body style='text-align:center; font-family:Arial;'>");

        out.println("<h1>Calculation Result</h1>");

        out.println("<h2>" + name + "</h2>");

        out.println("<p>First Number: " + num1 + "</p>");
        out.println("<p>Second Number: " + num2 + "</p>");
        out.println("<p>Operation: " + operationName + "</p>");

        out.println("<h2>Result = " + result + "</h2>");

        out.println("<br>");

        out.println("<a href='index.html'>Back</a>");

        out.println("</body>");
        out.println("</html>");
    }
}