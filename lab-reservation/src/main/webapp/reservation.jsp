<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.model.Reservation" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>预约记录 - 实验室设备预约系统</title>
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
<h3>设备预约记录</h3>
<table>
    <tr><th>记录 ID</th><th>设备名称</th><th>预约人</th><th>预约时间</th><th>用途</th><th>创建时间</th></tr>
    <%
        List<Reservation> list = (List<Reservation>) request.getAttribute("list");
        if (list != null && !list.isEmpty()) {
            for (Reservation r : list) {
    %>
    <tr>
        <td><%= r.getId() %></td>
        <td><%= r.getEquipmentName() %></td>
        <td><%= r.getUserName() %></td>
        <td><%= r.getReserveTime() %></td>
        <td><%= r.getPurpose() %></td>
        <td><%= r.getCreateTime() %></td>
    </tr>
    <% } } else { %>
    <tr><td colspan="6">暂无预约记录</td></tr>
    <% } %>
</table>
</body>
</html>
