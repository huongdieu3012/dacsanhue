<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="vi"><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1"><title>Tài khoản — Huế Vị</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<header><div class="nav"><a class="logo" href="${pageContext.request.contextPath}/home"><span class="logoMark">H</span>Huế Vị</a>
<nav><a href="${pageContext.request.contextPath}/home#san-pham">Sản phẩm</a><a href="${pageContext.request.contextPath}/home#gioi-thieu">Giới thiệu</a></nav></div></header>
<main class="pageWrap" style="max-width:480px">
<c:if test="${mode=='register'}"><h1>Đăng ký tài khoản</h1>
<c:if test="${not empty error}"><p style="color:#ff8a80">${error}</p></c:if>
<form class="form" method="post" action="${pageContext.request.contextPath}/auth">
<input type="hidden" name="action" value="register">
<input name="name" required placeholder="Họ tên">
<input name="phone" required placeholder="Số điện thoại">
<input name="email" type="email" required placeholder="Email">
<div class="passwordField"><input name="password" id="regPassword" type="password" required placeholder="Mật khẩu">
<button type="button" class="eyeBtn" onclick="togglePassword('regPassword',this)">👁</button></div>
<div class="passwordField"><input name="confirmPassword" id="confirmPassword" type="password" required placeholder="Nhập lại mật khẩu">
<button type="button" class="eyeBtn" onclick="togglePassword('confirmPassword',this)">👁</button></div>
<p class="hint" id="passwordMsg"></p>
<button>Đăng ký</button></form>
<p>Đã có tài khoản? <a href="${pageContext.request.contextPath}/auth?mode=login">Đăng nhập</a></p></c:if>
<c:if test="${mode=='forgot'}"><h1>Quên mật khẩu</h1>
<c:if test="${not empty error}"><p style="color:#ff8a80">${error}</p></c:if>
<c:if test="${not empty success}"><p style="color:#7ee2a8">${success}</p></c:if>
<form class="form" method="post" action="${pageContext.request.contextPath}/auth">
<input type="hidden" name="action" value="forgotPassword">
<input name="email" type="email" required placeholder="Email đã đăng ký">
<input name="phone" required placeholder="Số điện thoại đã đăng ký">
<div class="passwordField"><input name="newPassword" id="newPassword" type="password" required placeholder="Mật khẩu mới">
<button type="button" class="eyeBtn" onclick="togglePassword('newPassword',this)">👁</button></div>
<button>Đặt lại mật khẩu</button></form>
<p>Nhớ mật khẩu rồi? <a href="${pageContext.request.contextPath}/auth?mode=login">Đăng nhập</a></p></c:if>
<c:if test="${mode!='register'&&mode!='forgot'}"><h1>Đăng nhập</h1>
<c:if test="${not empty error}"><p style="color:#ff8a80">${error}</p></c:if>
<form class="form" method="post" action="${pageContext.request.contextPath}/auth">
<input type="hidden" name="action" value="login">
<input name="email" type="text" required placeholder="Email">
<div class="passwordField"><input name="password" id="loginPassword" type="password" required placeholder="Mật khẩu">
<button type="button" class="eyeBtn" onclick="togglePassword('loginPassword',this)">👁</button></div>
<button>Đăng nhập</button></form>
<p><a href="${pageContext.request.contextPath}/auth?mode=forgot">Quên mật khẩu?</a></p>
<p>Chưa có tài khoản? <a href="${pageContext.request.contextPath}/auth?mode=register">Đăng ký ngay</a></p></c:if>
</main><script>
function togglePassword(id,btn){const input=document.getElementById(id);
const show=input.type==='password'; input.type=show?'text':'password';
btn.textContent=show?'🙈':'👁';}
const reg=document.getElementById('regPassword'),confirm=document.getElementById('confirmPassword');
if(reg&&confirm){const check=()=>{const ok=reg.value===confirm.value;
document.getElementById('passwordMsg').textContent=
 confirm.value?(ok?'Mật khẩu nhập lại khớp.':'Mật khẩu nhập lại chưa khớp.'):'';
document.getElementById('passwordMsg').style.color=ok?'#7ee2a8':'#ff8a80';
confirm.setCustomValidity(ok?'':'Mật khẩu nhập lại chưa khớp');};
reg.addEventListener('input',check);confirm.addEventListener('input',check);}
</script></body></html>
a