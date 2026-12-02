<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.model.Equipment" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>新增预约 - 实验室设备预约系统</title>
    <style>
        body { font-family: "宋体", sans-serif; margin: 20px; }
        nav { margin-bottom: 16px; }
        nav a { margin-right: 16px; }
        .form { width: 420px; }
        label { display: block; margin-top: 12px; }
        input, select, textarea { width: 100%; padding: 8px; margin-top: 4px; }
        button { margin-top: 18px; padding: 10px 24px; background: #4a90d9; color: #fff; border: none; border-radius: 4px; }
        .msg { color: red; }
    </style>
</head>
<body>
<nav>
    <strong>当前用户：${loginUser}</strong>
    <a href="${pageContext.request.contextPath}/equipment">设备列表</a>
    <a href="${pageContext.request.contextPath}/reservation">预约记录</a>
    <a href="${pageContext.request.contextPath}/reservation/add">新增预约</a>
    <a href="${pageContext.request.contextPath}/logout">注销</a>
</nav>
<h3>新增设备预约</h3>
<% String msg = (String) request.getAttribute("msg"); %>
<% if (msg != null) { %><p class="msg"><%= msg %></p><% } %>
<div class="form">
    <form action="${pageContext.request.contextPath}/reservation/add" method="post">
        <label>选择设备
            <select name="equipmentId">
                <%
                    List<Equipment> equipments = (List<Equipment>) request.getAttribute("equipments");
                    if (equipments != null) {
                        for (Equipment e : equipments) {
                            String disabled = "已预约".equals(e.getStatus()) ? "disabled" : "";
                %>
                <option value="<%= e.getId() %>" <%= disabled %>>
                    <%= e.getName() %>（<%= e.getLocation() %>，<%= e.getStatus() %>）
                </option>
                <% } } %>
            </select>
        </label>
        <label>预约人
            <input type="text" name="userName">
        </label>
        <label>预约时间
            <input type="datetime-local" name="reserveTime">
        </label>
        <label>用途说明
            <textarea name="purpose" rows="3"></textarea>
        </label>
        <button type="submit">提交预约</button>
    </form>
</div>
</body>
</html>
