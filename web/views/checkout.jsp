<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="vi"><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1"><title>Đặt hàng — Huế Vị</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<header><div class="nav"><a class="logo" href="${pageContext.request.contextPath}/home"><span class="logoMark">H</span>Huế Vị</a>
<nav><a href="${pageContext.request.contextPath}/home#san-pham">Sản phẩm</a>
<c:if test="${not empty sessionScope.userName}"><a href="${pageContext.request.contextPath}/auth?mode=account">Tài khoản</a></c:if>
</nav></div></header>
<main class="pageWrap"><h1>Đặt hàng</h1>
<form method="post" action="${pageContext.request.contextPath}/checkout">
<input type="hidden" name="total" id="totalInput" value="${cartTotalValue}">
<div class="checkoutGrid"><div>
<section class="checkoutCard"><h2>Thông tin người nhận</h2>
<div class="formGrid">
<label>Tên người nhận<input name="customerName" required value="${sessionScope.userName}"></label>
<label>Số điện thoại<input name="phone" required placeholder="Số điện thoại"></label>
<label>Tỉnh/Thành phố<input name="province" required></label>
<label>Quận/Huyện (không bắt buộc)<input name="district"></label>
<label>Phường/Xã<input name="ward" required></label></div>
<label class="fullLabel">Số nhà, tên đường<input name="address" required></label>
<label class="fullLabel">Ghi chú (không bắt buộc)<textarea name="note" rows="3"></textarea></label>
</section>
<section class="checkoutCard"><h2>Phương thức thanh toán</h2>
<label class="payOption"><input type="radio" name="paymentMethod" value="Cash" checked onchange="toggleQR()">
<span>💵 <b>Thanh toán khi nhận hàng (COD)</b></span></label>
<label class="payOption"><input type="radio" name="paymentMethod" value="QR" onchange="toggleQR()">
<span>📱 <b>Chuyển khoản ngân hàng (QR)</b></span></label>
<label class="payOption"><input type="radio" name="paymentMethod" value="Nhận hàng trực tiếp tại shop" onchange="toggleQR()">
<span>🏪 <b>Nhận hàng trực tiếp tại shop</b></span></label>
<div id="qrBox" hidden><img id="qrImg" alt="Mã QR chuyển khoản" width="220" height="220">
<p>Quét mã QR để thanh toán <b class="price">${cartTotal}</b><br>
MB Bank: <b>0365343404</b> - PHAN THI HUONG DIEU<br>
Nội dung chuyển khoản: <b>HUEVI ${cartTotalValue}</b></p></div>
<p class="hint">Chuyển khoản: cửa hàng sẽ liên hệ xác nhận thanh toán sau khi bạn đặt hàng.</p>
</section></div>
<aside class="checkoutCard summaryCard"><h2>Đơn hàng của bạn</h2>
<c:forEach var="item" items="${cartItems}">
<div class="summaryItem"><div><b>${item.product.name}</b><br>
<span class="hint">${item.product.category}</span></div>
<span>x${item.qty}</span><b>${item.subtotal}</b></div></c:forEach>
<c:if test="${empty cartItems}"><p class="empty">Giỏ hàng đang trống.</p></c:if>
<label class="fullLabel">Mã giảm giá</label>
<div class="voucherList"><c:forEach var="v" items="${vouchers}">
<button type="button" class="voucherChip" onclick="pickVoucher('${v.code}')">
<b>${v.code}</b> giảm ${v.discountPercent}% · đơn từ ${v.formattedMinOrder}</button></c:forEach></div>
<div class="voucherForm"><input form="voucherApplyForm" id="voucherCode" name="code"
 placeholder="Ví dụ: HUEVI10" value="${voucherCode}">
<button form="voucherApplyForm" class="ghost" type="submit">Áp dụng</button></div>
<c:if test="${not empty voucherMsg}"><p class="hint">${voucherMsg}</p></c:if>
<p class="summaryRow"><span>Tạm tính</span><b>${cartSubtotal}</b></p>
<p class="summaryRow"><span>Giảm giá</span><b>-${discount}</b></p>
<p class="summaryRow"><span>Phí vận chuyển</span><b id="shipText">${cartShipping}</b></p>
<p class="summaryRow totalRow"><span>Tổng thanh toán</span><b id="totalText">${cartTotal}</b></p>
<p class="hint">Miễn phí vận chuyển cho đơn từ 300.000đ (sau giảm giá).</p>
<button class="orderBtn">Đặt hàng</button>
<p style="text-align:center"><a href="${pageContext.request.contextPath}/home?openCart=1">Quay lại giỏ hàng</a></p>
</aside></div></form>
<form id="voucherApplyForm" method="post" action="${pageContext.request.contextPath}/cart">
<input type="hidden" name="action" value="applyVoucher">
<input type="hidden" name="back" value="checkout"></form>
</main><script>
function pickVoucher(code){document.getElementById('voucherCode').value=code;}
function toggleQR(){const method=document.querySelector('input[name=paymentMethod]:checked').value;
const qr=method==='QR';
document.getElementById('qrBox').hidden=!qr;
const pickup=method==='Nhận hàng trực tiếp tại shop';
const ship=${cartShippingValue};
const total=${cartTotalValue}-(pickup?ship:0);
document.getElementById('shipText').textContent=pickup?'Miễn phí':'${cartShipping}';
document.getElementById('totalText').textContent=total.toLocaleString('vi-VN')+' đ';
document.getElementById('totalInput').value=total;
if(qr)document.getElementById('qrImg').src=
 'https://img.vietqr.io/image/MB-0365343404-compact2.png?amount=${cartTotalValue}'+
 '&addInfo='+encodeURIComponent('HUEVI ${cartTotalValue}')+
 '&accountName='+encodeURIComponent('PHAN THI HUONG DIEU');}
</script></body></html>
