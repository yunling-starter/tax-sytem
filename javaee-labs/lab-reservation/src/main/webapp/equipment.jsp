<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>设备列表 - 实验室设备预约系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body>
<header class="topbar">
    <div class="topbar-inner">
        <a class="brand" href="${pageContext.request.contextPath}/equipment">实验室设备预约</a>
        <nav class="nav">
            <a href="${pageContext.request.contextPath}/equipment">设备列表</a>
            <a href="${pageContext.request.contextPath}/reservation">预约记录</a>
            <a href="${pageContext.request.contextPath}/reservation/add">新增预约</a>
        </nav>
        <span class="user">当前用户：<b>${loginUser}</b></span>
        <a class="btn btn-ghost btn-sm" href="${pageContext.request.contextPath}/logout">注销</a>
    </div>
</header>

<main class="container">
    <div class="page-head">
        <div>
            <h1>实验室设备列表</h1>
            <p class="sub">共 ${fn:length(equipments)} 台设备，已预约设备不可重复预约</p>
        </div>
        <a class="btn" href="${pageContext.request.contextPath}/reservation/add">新增预约</a>
    </div>

    <div class="card">
        <table>
            <thead>
            <tr>
                <th style="width:90px;">设备 ID</th>
                <th>设备名称</th>
                <th>存放位置</th>
                <th style="width:110px;">状态</th>
                <th style="width:120px;">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="e" items="${equipments}">
                <tr>
                    <td>${e.id}</td>
                    <td><strong>${e.name}</strong></td>
                    <td>${e.location}</td>
                    <td>
                        <c:choose>
                            <c:when test="${e.status eq '空闲'}">
                                <span class="badge badge-free">空闲</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge badge-busy">已预约</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <c:choose>
                            <c:when test="${e.status eq '空闲'}">
                                <a class="btn btn-sm"
                                   href="${pageContext.request.contextPath}/reservation/add?equipmentId=${e.id}">预约</a>
                            </c:when>
                            <c:otherwise>
                                <span class="btn btn-sm disabled">不可预约</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty equipments}">
                <tr><td colspan="5" class="empty">暂无设备数据</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
