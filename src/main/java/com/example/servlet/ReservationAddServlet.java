package com.example.servlet;

import com.example.model.Reservation;
import com.example.service.ReservationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/reservation/add")
public class ReservationAddServlet extends HttpServlet {
    private final ReservationService service = new ReservationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("equipments", service.listEquipments());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        request.getRequestDispatcher("/add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            Long equipmentId = Long.valueOf(request.getParameter("equipmentId"));
            String userName = request.getParameter("userName");
            String reserveTime = request.getParameter("reserveTime");
            String purpose = request.getParameter("purpose");

            Timestamp ts = new Timestamp(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm").parse(reserveTime).getTime());

            Reservation r = new Reservation();
            r.setEquipmentId(equipmentId);
            r.setUserName(userName);
            r.setReserveTime(ts);
            r.setPurpose(purpose);
            service.add(r);
            response.sendRedirect(request.getContextPath() + "/reservation");
        } catch (Exception e) {
            request.setAttribute("msg", e.getMessage());
            try {
                request.setAttribute("equipments", service.listEquipments());
            } catch (SQLException ignore) { }
            request.getRequestDispatcher("/add.jsp").forward(request, response);
        }
    }
}
