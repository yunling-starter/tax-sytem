package com.example.servlet;

import com.example.util.DBUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/health")
public class HealthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        boolean dbUp = false;
        String dbMsg = "数据库连接失败";
        Connection conn = null;
        try {
            conn = DBUtil.getConnection();
            dbUp = (conn != null && !conn.isClosed());
            if (dbUp) {
                dbMsg = "数据库连接正常";
            }
        } catch (Exception e) {
            dbMsg = "数据库连接异常：" + e.getMessage();
        } finally {
            DBUtil.close(conn, null, null);
        }

        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        PrintWriter out = response.getWriter();
        out.println("<html><head><meta charset='UTF-8'><title>健康检查</title></head><body>");
        out.println("<h3>服务健康检查</h3>");
        out.println("<p>服务状态：UP（Tomcat 应用已启动）</p>");
        out.println("<p>数据库状态：" + (dbUp ? "UP" : "DOWN") + " — " + dbMsg + "</p>");
        out.println("<p>检查时间：" + time + "</p>");
        out.println("</body></html>");
    }
}
