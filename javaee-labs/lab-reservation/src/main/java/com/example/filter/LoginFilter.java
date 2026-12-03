package com.example.filter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录检查 + 统一编码过滤器。
 * 拦截路径：设备、预约列表、新增预约、取消预约；登录页与静态资源放行。
 */
@WebFilter(filterName = "loginFilter",
        urlPatterns = {"/equipment", "/reservation", "/reservation/add", "/reservation/cancel"})
public class LoginFilter implements Filter {

    @Override
    public void doFilter(javax.servlet.ServletRequest req, javax.servlet.ServletResponse resp,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        chain.doFilter(req, resp);
    }
}
