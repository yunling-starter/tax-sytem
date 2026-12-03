<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>登录 - 实验室设备预约系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body class="login-page">
<div class="login-box">
    <h1>实验室设备预约系统</h1>
    <p class="sub">JavaEE8 · Servlet/JSP · MySQL</p>
    <c:if test="${not empty msg}">
        <div class="alert">${msg}</div>
    </c:if>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="field">
            <label for="username">用户名</label>
            <input id="username" type="text" name="username" placeholder="admin" autocomplete="username">
        </div>
        <div class="field">
            <label for="password">密码</label>
            <input id="password" type="password" name="password" placeholder="请输入密码" autocomplete="current-password">
        </div>
        <button class="btn" type="submit">登 录</button>
    </form>
    <p class="hint" style="text-align:center;margin-top:18px;">演示账号：admin / 123456</p>
</div>
</body>
</html>
