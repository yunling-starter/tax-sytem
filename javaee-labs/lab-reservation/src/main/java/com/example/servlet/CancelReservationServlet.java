package com.example.servlet;

import com.example.service.ReservationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;

/**
 * 取消预约：只接受 POST，成功后重定向回列表并提示。
 */
@WebServlet("/reservation/cancel")
public class CancelReservationServlet extends HttpServlet {
    private final ReservationService service = new ReservationService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String message;
        try {
            service.cancel(Long.valueOf(request.getParameter("id")));
            message = "已取消预约，设备状态恢复为空闲";
        } catch (NumberFormatException e) {
            message = "无效的预约记录 ID";
        } catch (IllegalArgumentException e) {
            message = e.getMessage();
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        response.sendRedirect(request.getContextPath() + "/reservation?msg="
                + URLEncoder.encode(message, "UTF-8"));
    }
}
