<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>新增预约 - 实验室设备预约系统</title>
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
            <h1>新增设备预约</h1>
            <p class="sub">预约时间必须晚于当前时间，已预约设备不可选择</p>
        </div>
    </div>

    <c:if test="${not empty msg}">
        <div class="alert">${msg}</div>
    </c:if>

    <div class="card form-card">
        <form action="${pageContext.request.contextPath}/reservation/add" method="post">
            <div class="field">
                <label for="equipmentId">选择设备</label>
                <select id="equipmentId" name="equipmentId" required>
                    <option value="">请选择设备</option>
                    <c:forEach var="e" items="${equipments}">
                        <option value="${e.id}"
                                <c:if test="${e.status eq '已预约'}">disabled</c:if>
                                <c:if test="${param.equipmentId eq e.id}">selected</c:if>>
                            ${e.name}（${e.location}，${e.status}）
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="field">
                <label for="userName">预约人</label>
                <input id="userName" type="text" value="${loginUser}" readonly>
                <p class="hint">预约人取自当前登录会话，不可手工修改</p>
            </div>
            <div class="field">
                <label for="reserveTime">预约时间</label>
                <input id="reserveTime" type="datetime-local" name="reserveTime" required>
            </div>
            <div class="field">
                <label for="purpose">用途说明</label>
                <textarea id="purpose" name="purpose" rows="3" maxlength="200"
                          placeholder="例如：打印课程设计报告"></textarea>
            </div>
            <button class="btn" type="submit">提交预约</button>
            <a class="btn btn-ghost" href="${pageContext.request.contextPath}/reservation">返回列表</a>
        </form>
    </div>
</main>
<script>
    var input = document.getElementById('reserveTime');
    var now = new Date();
    now.setMinutes(now.getMinutes() - now.getTimezoneOffset());
    input.min = now.toISOString().slice(0, 16);
</script>
</body>
</html>
