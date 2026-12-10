<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="vi"><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1"><title>Huế Vị — Đặc Sản Huế</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<header><div class="nav"><a class="logo" href="${pageContext.request.contextPath}/home"><span class="logoMark">H</span>Huế Vị</a>
<nav><a href="${pageContext.request.contextPath}/home#san-pham">Sản phẩm</a><a href="${pageContext.request.contextPath}/home#gioi-thieu">Giới thiệu</a>
<a href="${pageContext.request.contextPath}/admin">Quản trị</a></nav></div></header>

<main class="pageWrap"><h1>Giỏ hàng của bạn</h1>
<c:if test="${empty items}"><p class="empty">Giỏ hàng trống. <a href="${pageContext.request.contextPath}/home">Tiếp tục mua sắm</a></p></c:if>
<c:if test="${not empty items}"><div ><table><tr><th>Sản phẩm</th><th>Số lượng</th><th>Thành tiền</th><th></th></tr>
<c:forEach var="i" items="${items}"><tr><td>${i.product.emoji} ${i.product.name}</td><td>${i.qty}</td><td>${i.subtotal}</td>
<td><form method="post" action="${pageContext.request.contextPath}/cart">
<input type="hidden" name="action" value="remove"><input type="hidden" name="id" value="${i.product.id}">
<button class="ghost">Xóa</button></form></td></tr></c:forEach></table>
<aside class="summary"><h2>Tóm tắt đơn hàng</h2>
<p><span>Tạm tính</span><b>${subtotal}</b></p><p><span>Phí ship</span><b>${ship}</b></p>
<p class="hint">${freeShipHint}</p><hr><p class="grand"><span>Tổng cộng</span><b>${total}</b></p>
<form class="form" method="post" action="${pageContext.request.contextPath}/checkout">
<input type="hidden" name="total" value="${totalValue}">
<input name="customerName" required placeholder="Họ tên"><input name="phone" required placeholder="Số điện thoại">
<input name="address" required placeholder="Địa chỉ giao hàng"><button>Đặt hàng (COD)</button></form></aside></div></c:if></main>


<button id="chatBtn" onclick="toggleChat()">💬<span class="dot"></span></button>
<div id="chatBox"><div id="chatHead"><span class="avatar">H</span>
<div>Trợ lý Huế Vị<br><small style="font-weight:400">Thường trả lời ngay</small></div>
<span style="margin-left:auto;cursor:pointer" onclick="toggleChat()">✕</span></div>
<div id="chatMsgs"><div class="bot">Dạ chào bạn! Mình là trợ lý của Huế Vị. Bạn muốn hỏi giá, phí ship hay cách đặt hàng ạ?</div></div>
<div class="quick"><button onclick="quickAsk('Phí ship bao nhiêu?')">Phí ship?</button>
<button onclick="quickAsk('Mè xửng giá bao nhiêu?')">Giá mè xửng</button>
<button onclick="quickAsk('Cách đặt hàng như thế nào?')">Cách đặt hàng</button>
<button onclick="quickAsk('Thanh toán bằng cách nào?')">Thanh toán</button></div>
<div id="chatInput"><input id="chatText" placeholder="Nhập tin nhắn..." onkeydown="if(event.key==='Enter')sendChat()">
<button onclick="sendChat()">Gửi</button></div></div>
<script>const CTX="${pageContext.request.contextPath}";</script>
<script src="${pageContext.request.contextPath}/js/chat.js"></script>
</body></html>
