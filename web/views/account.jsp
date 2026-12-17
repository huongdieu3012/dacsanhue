<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="vi"><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1"><title>Tài khoản — Huế Vị</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<header><div class="nav"><a class="logo" href="${pageContext.request.contextPath}/home"><span class="logoMark">H</span>Huế Vị</a>
<nav><a href="${pageContext.request.contextPath}/home#san-pham">Sản phẩm</a></nav></div></header>
<main class="pageWrap"><h1>Tài khoản của tôi</h1>
<section class="checkoutCard"><h2>Thông tin tài khoản</h2>
<p>Họ tên: <b>${sessionScope.userName}</b></p>
<p>Email: <b>${sessionScope.userEmail}</b></p>
<p>Vai trò: <b>${empty sessionScope.admin?'Khách hàng':'Admin'}</b></p>
<form method="post" action="${pageContext.request.contextPath}/auth"><input type="hidden" name="action" value="logout">
<button class="ghost">Đăng xuất</button></form></section>
<section class="checkoutCard"><h2>Đơn hàng của tôi</h2>
<table><tr><th>Mã đơn</th><th>SĐT</th><th>Địa chỉ</th><th>Tổng tiền</th><th>Thanh toán</th><th>Trạng thái</th><th>Ngày đặt</th></tr>
<c:forEach var="o" items="${myOrders}"><tr><td>#${o.id}</td><td>${o.phone}</td>
<td>${o.address}</td><td>${o.formattedTotal}</td><td>${o.paymentMethod}</td><td><span class="orderStatus ${o.status=='Đã giao'?'done':(o.status=='Đã hủy'?'cancel':(o.status=='Đang giao'?'shipping':'new'))}">${o.status}</span>
<div class="orderSteps"><span class="on">Mới đặt</span><span class="${o.status=='Đang giao'||o.status=='Đã giao'?'on':''}">Đang giao</span><span class="${o.status=='Đã giao'?'on':''}">Đã giao</span></div></td><td>${o.createdAt}</td></tr></c:forEach>
</table><c:if test="${empty myOrders}"><p class="empty">Bạn chưa có đơn hàng nào.</p></c:if></section>
</main></body></html>