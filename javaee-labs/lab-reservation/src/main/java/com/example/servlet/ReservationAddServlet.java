package com.example.servlet;

import com.example.model.Reservation;
import com.example.service.ReservationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.sql.Timestamp;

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
        Reservation r = new Reservation();
        try {
            r.setEquipmentId(Long.valueOf(request.getParameter("equipmentId")));
            HttpSession session = request.getSession(false);
            String loginUser = session == null ? null : (String) session.getAttribute("loginUser");
            r.setUserName(loginUser);
            String time = request.getParameter("reserveTime");
            r.setReserveTime(Timestamp.valueOf(time.replace('T', ' ') + ":00"));
            r.setPurpose(request.getParameter("purpose"));
            service.add(r);
            redirectWithMessage(request, response, "预约成功：" + r.getEquipmentName());
        } catch (NumberFormatException e) {
            forwardError(request, response, "请选择有效的设备");
        } catch (IllegalArgumentException e) {
            forwardError(request, response, e.getMessage());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void forwardError(HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        request.setAttribute("msg", message);
        try {
            request.setAttribute("equipments", service.listEquipments());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        request.getRequestDispatcher("/add.jsp").forward(request, response);
    }

    private void redirectWithMessage(HttpServletRequest request, HttpServletResponse response, String message)
            throws IOException {
        response.sendRedirect(request.getContextPath() + "/reservation?msg="
                + URLEncoder.encode(message, "UTF-8"));
    }
}
