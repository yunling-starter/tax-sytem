package com.example.servlet;

import com.example.service.ReservationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/reservation")
public class ReservationServlet extends HttpServlet {
    private final ReservationService service = new ReservationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("list", service.listAll());
            request.setAttribute("now", System.currentTimeMillis());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        request.getRequestDispatcher("/reservation.jsp").forward(request, response);
    }
}
