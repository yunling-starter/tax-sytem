<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.model.Equipment" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>设备列表 - 实验室设备预约系统</title>
    <style>
        body { font-family: "宋体", sans-serif; margin: 20px; }
        nav { margin-bottom: 16px; }
        nav a { margin-right: 16px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #999; padding: 8px; text-align: center; }
        th { background: #d9d9d9; }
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
<h3>实验室设备列表</h3>
<table>
    <tr><th>设备 ID</th><th>设备名称</th><th>存放位置</th><th>状态</th></tr>
    <%
        List<Equipment> equipments = (List<Equipment>) request.getAttribute("equipments");
        if (equipments != null) {
            for (Equipment e : equipments) {
    %>
    <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getName() %></td>
        <td><%= e.getLocation() %></td>
        <td><%= e.getStatus() %></td>
    </tr>
    <% } } %>
</table>
</body>
</html>
