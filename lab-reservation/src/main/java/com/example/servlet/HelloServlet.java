package com.example.servlet;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        System.out.println("[生命周期] init() 被调用");
    }

    @Override
    public void service(ServletRequest req, ServletResponse resp)
            throws ServletException, IOException {
        System.out.println("[生命周期] service() 处理一次请求");
        super.service(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "同学";
        }

        PrintWriter out = response.getWriter();
        Date now = new Date();
        out.println("<html><body>");
        out.println("<h3>你好，" + name + "！</h3>");
        out.println("<p>当前服务器时间：" + now + "</p>");
        out.println("<p>本项目基于 JavaEE8 / javax.*，运行于 Tomcat9。</p>");
        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        System.out.println("[生命周期] destroy() 被调用");
    }
}
