<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>预约记录 - 实验室设备预约系统</title>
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
            <h1>设备预约记录</h1>
            <p class="sub">共 ${fn:length(list)} 条记录，仅可取消尚未开始的预约</p>
        </div>
        <a class="btn" href="${pageContext.request.contextPath}/reservation/add">新增预约</a>
    </div>

    <c:if test="${not empty param.msg}">
        <div class="alert alert-ok">${param.msg}</div>
    </c:if>

    <div class="card">
        <table>
            <thead>
            <tr>
                <th style="width:80px;">ID</th>
                <th>设备名称</th>
                <th>预约人</th>
                <th>预约时间</th>
                <th>用途</th>
                <th>创建时间</th>
                <th style="width:100px;">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="r" items="${list}">
                <tr>
                    <td>${r.id}</td>
                    <td><strong>${r.equipmentName}</strong></td>
                    <td>${r.userName}</td>
                    <td><fmt:formatDate value="${r.reserveTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                    <td>${r.purpose}</td>
                    <td><fmt:formatDate value="${r.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${r.reserveTime.time > now}">
                                <form action="${pageContext.request.contextPath}/reservation/cancel" method="post"
                                      onsubmit="return confirm('确定取消该预约吗？');">
                                    <input type="hidden" name="id" value="${r.id}">
                                    <button class="btn btn-danger btn-sm" type="submit">取消</button>
                                </form>
                            </c:when>
                            <c:otherwise>
                                <span class="hint">已结束</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty list}">
                <tr><td colspan="7" class="empty">暂无预约记录</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
