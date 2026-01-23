<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>快递管理系统</title>
    <meta name="Copyright" content="Douco Design." />
    <jsp:include page="resource.jsp"></jsp:include>
</head>
<body>
<div id="dcWrap">
    <jsp:include page="head.jsp"></jsp:include>
    <jsp:include page="menu.jsp"></jsp:include>
    <div id="dcMain"> <!-- 当前位置 -->
        <div id="urHere">快递管理系统</div> <div id="index" class="mainBox"
                                                 style="padding-top:18px;height:auto!important;height:550px;min-height:550px;">
            <div class="warning">欢迎光临：${user.nickname}</div>
        </div>
    </div>
    <div class="clear"></div>
    <jsp:include page="footer.jsp"></jsp:include>
    <div class="clear"></div> </div>

</body>
</html>