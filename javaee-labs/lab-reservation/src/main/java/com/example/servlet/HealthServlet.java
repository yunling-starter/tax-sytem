package com.example.servlet;

import com.example.util.DBUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 健康检查接口：部署后用于判断 Web 容器与数据库是否同时可用。
 * 返回 JSON，数据库异常时 HTTP 503。
 */
@WebServlet("/health")
public class HealthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        boolean dbUp;
        String dbError = null;
        try {
            DBUtil.ping();
            dbUp = true;
        } catch (SQLException e) {
            dbUp = false;
            dbError = e.getMessage();
        }
        response.setStatus(dbUp ? HttpServletResponse.SC_OK : HttpServletResponse.SC_SERVICE_UNAVAILABLE);
        PrintWriter out = response.getWriter();
        out.print("{\"status\":\"" + (dbUp ? "ok" : "down")
                + "\",\"service\":\"lab-reservation\",\"db\":\"" + (dbUp ? "up" : "down")
                + "\",\"time\":\"" + time + "\"");
        if (dbError != null) {
            out.print(",\"error\":\"" + dbError.replace("\"", "'") + "\"");
        }
        out.print("}");
    }
}
