<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>登录 - 实验室设备预约系统</title>
    <style>
        body { font-family: "宋体", sans-serif; background: #f4f6f8; }
        .box { width: 360px; margin: 80px auto; background: #fff; padding: 30px; border: 1px solid #ccc; border-radius: 6px; }
        h2 { text-align: center; }
        label { display: block; margin-top: 12px; }
        input { width: 100%; padding: 8px; margin-top: 4px; }
        button { width: 100%; margin-top: 18px; padding: 10px; background: #4a90d9; color: #fff; border: none; border-radius: 4px; }
        .msg { color: red; text-align: center; margin-top: 10px; }
    </style>
</head>
<body>
<div class="box">
    <h2>用户登录</h2>
    <% String msg = (String) request.getAttribute("msg"); %>
    <% if (msg != null) { %>
        <p class="msg"><%= msg %></p>
    <% } %>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <label>用户名
            <input type="text" name="username" placeholder="admin">
        </label>
        <label>密码
            <input type="password" name="password" placeholder="123456">
        </label>
        <button type="submit">登 录</button>
    </form>
</div>
</body>
</html>
