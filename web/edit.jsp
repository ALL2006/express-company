<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<head>
  <jsp:include page="resource.jsp"></jsp:include>
</head>
<body>
<div id="dcWrap">
  <div id="dcHead">
    <jsp:include page="head.jsp"/>
  </div>
  <!-- dcHead 结束 -->
  <div id="dcLeft">
    <jsp:include page="menu.jsp"/>
  </div>
  <div id="dcMain">
    <!-- 当前位置 -->
    <div id="urHere">快递管理系统<b>></b><strong>编辑快递</strong></div>
    <div
            id="manager" class="mainBox"
            style="height:auto!important;height:550px;min-height:550px;">
      <h3><a href="/delivery/index.jsp" class="actionBtn">返回首页</a>编辑快递</h3>

      <form action="/delivery/delivery/update" method="post">
        <!-- 修改的参照id-->
        <input type="hidden" name="id" value="${map.delivery.id}"/>
        <table width="100%" border="0" cellpadding="8" cellspacing="0"
               class="tableBasic">
          <tr>
            <td width="100" align="right">收件人</td>
            <td>
              <input type="text" name="deliveryName" size="40"
                     class="inpMain" value="${map.delivery.deliveryName}"/>
            </td>
          </tr>
          <tr>
            <td width="100" align="right">快递公司</td>
            <td>
              <select name="companyId">
                <option value>请选择</option>
                <c:forEach items="${map.companyList}" var="company">
                  <option value="${company.id}">${company.companyName}</option>
                </c:forEach>
              </select>
            </td>
          </tr>
          <tr>
            <td width="100" align="right">手机号</td>
            <td>
              <input type="text" size="40" class="inpMain" name="phone" value="${map.delivery.phone}"/>
            </td>
          </tr>
          <tr>
            <td align="right">收货地址</td>
            <td>
              <input type="text" name="address" value="${map.delivery.address}" size="40"
                     class="inpMain" />
            </td>
          </tr>
          <tr>
            <td align="right">收货日期</td>
            <td>
              <input type="text" name="sendTime" value="${map.delivery.sendTime}" size="40" class="inpMain"
                     placeholder="yyyy-MM-dd" />
            </td>
          </tr>
          <tr>
            <td align="right">收货状态</td>
            <td>
              <input type="radio" name="state" value="1" ${map.delivery.state==1?'checked':''} size="40" /> 已签收
              <input type="radio" name="state" value="0" ${map.delivery.state==0?'checked':''} size="40" /> 未签收
            </td>
          </tr>
          <tr>
            <td></td>
            <td>
              <input type="submit" name="submit" class="btn" value="提交" />
            </td>
          </tr>
        </table>
      </form>
    </div>
  </div>
  <div class="clear"></div>
  <jsp:include page="footer.jsp"></jsp:include>
  <div class="clear"></div> </div>
</body>
</html>