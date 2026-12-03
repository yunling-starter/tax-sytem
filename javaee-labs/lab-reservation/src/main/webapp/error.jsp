<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>页面出错了 - 实验室设备预约系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/style.css">
</head>
<body>
<main class="container">
    <div class="card form-card" style="margin-top:60px;">
        <h1>页面出错了</h1>
        <p class="sub">错误码：${requestScope['javax.servlet.error.status_code']}</p>
        <div class="alert" style="margin-top:16px;">
            ${requestScope['javax.servlet.error.message']}
        </div>
        <p><a class="btn" href="${pageContext.request.contextPath}/equipment">返回设备列表</a></p>
    </div>
</main>
</body>
</html>
