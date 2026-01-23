<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="dcHead">
    <div id="head">
        <div class="logo"><a href="/delivery/index.jsp"><img width="100px"
                                                   height="25px" src="/delivery/images/dclogo.gif"
                                                   alt="logo"></a></div>
        <div class="nav">
            <ul class="navRight">
                <li class="M noLeft"><a
                        href="JavaScript:void(0);">您好，${user.nickname}</a>
                    <div class="drop mUser">
                        <a href="/delivery/user/toPasswordPage">修改密码</a>
                    </div>
                </li>
                <li class="noRight"><a
                        href="/delivery/user/logout">退出</a></li>
            </ul>
        </div>
    </div>
</div>