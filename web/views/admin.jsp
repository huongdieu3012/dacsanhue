<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="vi"><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1"><title>Quản lý — Huế Vị</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<header><div class="nav"><a class="logo" href="${pageContext.request.contextPath}/home"><span class="logoMark">H</span>Huế Vị</a>
<nav><a href="${pageContext.request.contextPath}/home">Trang chủ</a></nav>
<form method="post" action="${pageContext.request.contextPath}/admin"><input type="hidden" name="action" value="logout">
<button class="ghost">Đăng xuất</button></form></div></header>
<main class="pageWrap"><h1>Trang quản lý</h1>
<div class="statGrid">
<div class="statCard"><span>Doanh thu</span><b>${revenue}</b></div>
<div class="statCard"><span>Đơn hàng</span><b>${orderCount}</b></div>
<div class="statCard"><span>Sản phẩm</span><b>${productCount}</b></div>
<div class="statCard"><span>Người dùng</span><b>${userCount}</b></div></div>
<div class="tabs">
<button onclick="showTab('tongquan',this)" class="active">Doanh thu</button>
<button onclick="showTab('sanpham',this)">Quản lý sản phẩm</button>
<button onclick="showTab('themsanpham',this)">Thêm sản phẩm</button>
<button onclick="showTab('donhang',this)">Quản lý đơn hàng</button>
<button onclick="showTab('nguoidung',this)">Quản lý người dùng</button>
<button onclick="showTab('voucher',this)">Quản lý voucher</button>
<button onclick="showTab('danhgia',this)">Đánh giá</button>
<button onclick="showTab('danhmuc',this)">Quản lý danh mục</button>
<button onclick="showTab('tinnhan',this)">Tin nhắn khách hàng</button>
<button onclick="showTab('gopy',this)">Góp ý khách hàng</button></div>

<section class="tabPane" id="tongquan"><h2>Doanh thu</h2>
<p>Tổng doanh thu từ các đơn hàng: <b class="price">${revenue}</b></p>
<table><tr><th>Mã đơn</th><th>Khách hàng</th><th>Tổng tiền</th><th>Trạng thái</th><th>Ngày đặt</th></tr>
<c:forEach var="o" items="${orders}"><tr><td>#${o.id}</td><td>${o.customerName}</td>
<td>${o.formattedTotal}</td><td>${o.status}</td><td>${o.createdAt}</td></tr></c:forEach></table>
<c:if test="${empty orders}"><p class="empty">Chưa có đơn hàng nào.</p></c:if></section>

<section class="tabPane" id="sanpham" hidden><h2>Quản lý sản phẩm</h2>
<table><tr><th>Ảnh</th><th>Tên</th><th>Danh mục</th><th>Giá</th><th>Tồn kho</th><th>Sửa / Xóa</th></tr>
<c:forEach var="p" items="${products}"><tr>
<td><img class="adminThumb" src="${pageContext.request.contextPath}/${p.image}" alt=""></td><td>${p.name}</td>
<td>${p.category}</td><td>${p.formattedPrice}</td><td>${p.stock}</td>
<td><details><summary>Sửa</summary>
<form class="form" method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="updateProduct"><input type="hidden" name="tab" value="sanpham">
<input type="hidden" name="id" value="${p.id}">
<input name="name" value="${p.name}" required><input name="category" value="${p.category}" required>
<input name="price" type="number" value="${p.price}" required>
<input name="stock" type="number" value="${p.stock}" required>
<input name="description" value="${p.description}"><button>Lưu thay đổi</button></form></details>
<form method="post" action="${pageContext.request.contextPath}/admin" onsubmit="return confirm('Xóa sản phẩm này?')">
<input type="hidden" name="action" value="delete"><input type="hidden" name="tab" value="sanpham">
<input type="hidden" name="id" value="${p.id}"><button class="ghost">Xóa</button></form></td></tr></c:forEach>
</table></section>

<section class="tabPane" id="themsanpham" hidden><h2>Thêm sản phẩm</h2>
<form class="form adminForm" method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="add"><input type="hidden" name="tab" value="sanpham">
<input name="name" required placeholder="Tên sản phẩm">
<input name="category" required placeholder="Danh mục (Bánh Huế, Mắm &amp; Chua, Chè &amp; Trà, Quà Huế)">
<input name="price" type="number" required placeholder="Giá (VNĐ)">
<input name="stock" type="number" required placeholder="Số lượng tồn kho">
<input name="emoji" placeholder="Biểu tượng (ví dụ 🍬)">
<input name="description" placeholder="Mô tả sản phẩm">
<input name="imageUrl" placeholder="Link ảnh sản phẩm (https://...)">
<button>Thêm sản phẩm</button></form></section>

<section class="tabPane" id="donhang" hidden><h2>Quản lý đơn hàng</h2>
<table><tr><th>Mã</th><th>Khách hàng</th><th>SĐT</th><th>Địa chỉ</th><th>Tổng</th><th>Thanh toán</th><th>Trạng thái</th></tr>
<c:forEach var="o" items="${orders}"><tr><td>#${o.id}</td><td>${o.customerName}</td>
<td>${o.phone}</td><td>${o.address}</td><td>${o.formattedTotal}</td><td>${o.paymentMethod}</td>
<td><form method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="orderStatus"><input type="hidden" name="tab" value="donhang">
<input type="hidden" name="id" value="${o.id}">
<select name="status" onchange="this.form.submit()">
<option ${o.status=='Mới đặt'?'selected':''}>Mới đặt</option>
<option ${o.status=='Đang giao'?'selected':''}>Đang giao</option>
<option ${o.status=='Đã giao'?'selected':''}>Đã giao</option>
<option ${o.status=='Đã hủy'?'selected':''}>Đã hủy</option></select></form></td></tr></c:forEach></table>
<c:if test="${empty orders}"><p class="empty">Chưa có đơn hàng nào.</p></c:if></section>

<section class="tabPane" id="nguoidung" hidden><h2>Quản lý người dùng</h2>
<form class="form adminForm" method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="addUser"><input type="hidden" name="tab" value="nguoidung">
<input name="name" required placeholder="Họ tên"><input name="phone" placeholder="Số điện thoại">
<input name="email" placeholder="Email">
<select name="role"><option>Khách hàng</option><option>Admin</option></select>
<button>Thêm người dùng</button></form>
<table><tr><th>Tên</th><th>SĐT</th><th>Email</th><th>Vai trò</th><th></th></tr>
<c:forEach var="u" items="${users}"><tr><td>${u.name}</td><td>${u.phone}</td>
<td>${u.email}</td><td>${u.role}</td>
<td><form method="post" action="${pageContext.request.contextPath}/admin" onsubmit="return confirm('Xóa người dùng này?')">
<input type="hidden" name="action" value="deleteUser"><input type="hidden" name="tab" value="nguoidung">
<input type="hidden" name="id" value="${u.id}"><button class="ghost">Xóa</button></form></td></tr></c:forEach>
</table></section>

<section class="tabPane" id="voucher" hidden><h2>Quản lý voucher</h2>
<form class="form adminForm" method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="addVoucher"><input type="hidden" name="tab" value="voucher">
<input name="code" required placeholder="Mã voucher (ví dụ HUEVI10)">
<input name="discountPercent" type="number" min="1" max="100" required placeholder="Giảm (%)">
<input name="minOrder" type="number" required placeholder="Đơn tối thiểu (VNĐ)">
<input name="quantity" type="number" required placeholder="Số lượt dùng">
<input name="description" placeholder="Mô tả"><button>Tạo voucher</button></form>
<table><tr><th>Mã</th><th>Giảm</th><th>Đơn tối thiểu</th><th>Lượt dùng</th><th>Mô tả</th><th></th></tr>
<c:forEach var="v" items="${vouchers}"><tr><td><b>${v.code}</b></td><td>${v.discountPercent}%</td>
<td>${v.formattedMinOrder}</td><td>${v.quantity}</td><td>${v.description}</td>
<td><form method="post" action="${pageContext.request.contextPath}/admin" onsubmit="return confirm('Xóa voucher này?')">
<input type="hidden" name="action" value="deleteVoucher"><input type="hidden" name="tab" value="voucher">
<input type="hidden" name="id" value="${v.id}"><button class="ghost">Xóa</button></form></td></tr></c:forEach>
</table></section>

<section class="tabPane" id="danhgia" hidden><h2>Đánh giá sản phẩm</h2>
<table><tr><th>Sản phẩm (mã)</th><th>Khách hàng</th><th>Sao</th><th>Nội dung</th><th></th></tr>
<c:forEach var="r" items="${reviews}"><tr><td>#${r.productId}</td><td>${r.customerName}</td>
<td class="stars">${r.stars}</td><td>${r.comment}</td>
<td><form method="post" action="${pageContext.request.contextPath}/admin" onsubmit="return confirm('Xóa đánh giá này?')">
<input type="hidden" name="action" value="deleteReview"><input type="hidden" name="tab" value="danhgia">
<input type="hidden" name="id" value="${r.id}"><button class="ghost">Xóa</button></form></td></tr></c:forEach>
</table></section>
<section class="tabPane" id="danhmuc" hidden><h2>Quản lý danh mục</h2>
<form class="form adminForm" method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="addCategory"><input type="hidden" name="tab" value="danhmuc">
<input name="name" required placeholder="Tên danh mục">
<input name="description" placeholder="Mô tả danh mục">
<button>Thêm danh mục</button></form>
<table><tr><th>Tên danh mục</th><th>Mô tả</th><th>Sửa / Xóa</th></tr>
<c:forEach var="c" items="${categories}"><tr><td>${c.name}</td><td>${c.description}</td>
<td><details><summary>Sửa</summary>
<form class="form" method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="updateCategory"><input type="hidden" name="tab" value="danhmuc">
<input type="hidden" name="id" value="${c.id}">
<input name="name" value="${c.name}" required>
<input name="description" value="${c.description}">
<button>Lưu thay đổi</button></form></details>
<form method="post" action="${pageContext.request.contextPath}/admin" onsubmit="return confirm('Xóa danh mục này?')">
<input type="hidden" name="action" value="deleteCategory"><input type="hidden" name="tab" value="danhmuc">
<input type="hidden" name="id" value="${c.id}"><button class="ghost">Xóa</button></form></td></tr></c:forEach>
</table></section>
<section class="tabPane" id="tinnhan" hidden><h2>Tin nhắn khách hàng</h2>
<div class="messenger">
<aside class="chatList"><h3>Đoạn chat</h3>
<c:forEach var="name" items="${chatCustomers}">
<a class="chatPerson ${name==selectedChat?'active':''}" href="${pageContext.request.contextPath}/admin?chat=${name}#tinnhan">
<span class="chatAvatar">${name.substring(0,1)}</span><span><b>${name}</b><br><small>Khách hàng</small></span></a>
</c:forEach>
<c:if test="${empty chatCustomers}"><p class="empty">Chưa có khách nhắn tin.</p></c:if>
</aside>
<div class="chatWindow">
<div class="chatHead"><span class="chatAvatar">${selectedChat==null?'?':selectedChat.substring(0,1)}</span>
<span><b>${selectedChat==null?'Chưa chọn khách':selectedChat}</b><br><small>Đang hoạt động</small></span></div>
<div class="chatBody" id="chatBody">
<c:forEach var="m" items="${chatMessages}">
<div class="bubbleRow ${m.sender=='admin'?'mine':''}"><div class="bubble ${m.sender=='admin'?'mine':''}">
<p>${m.message}</p><small>${m.createdAt}</small></div></div>
</c:forEach>
<c:if test="${empty chatMessages}"><p class="empty">Chưa có tin nhắn trong đoạn chat này.</p></c:if>
</div>
<form class="chatSend" method="post" action="${pageContext.request.contextPath}/admin">
<input type="hidden" name="action" value="replyMessage"><input type="hidden" name="tab" value="tinnhan">
<input type="hidden" name="customerName" value="${selectedChat}">
<input name="message" required placeholder="Nhập tin nhắn trả lời khách..." autocomplete="off">
<button>Gửi</button></form>
</div></div></section>
<section class="tabPane" id="gopy" hidden><h2>Góp ý khách hàng</h2>
<table><tr><th>Khách hàng</th><th>Đánh giá</th><th>Nội dung góp ý</th><th>Thời gian</th></tr>
<c:forEach var="f" items="${feedbacks}"><tr><td>${f.customerName}</td><td>${f.rating} sao</td>
<td>${f.content}</td><td>${f.createdAt}</td></tr></c:forEach></table>
<c:if test="${empty feedbacks}"><p class="empty">Chưa có góp ý nào.</p></c:if></section>
</main>
<script>
function showTab(id,btn){document.querySelectorAll('.tabPane').forEach(p=>p.hidden=p.id!==id);
document.querySelectorAll('.tabs button').forEach(b=>b.classList.remove('active'));
if(btn)btn.classList.add('active');location.hash=id;}
if(location.hash){const id=location.hash.slice(1);
const btn=[...document.querySelectorAll('.tabs button')].find(b=>b.getAttribute('onclick').includes(id));
if(document.getElementById(id))showTab(id,btn);}
document.getElementById('chatBody').scrollTop=999999;
</script></body></html>
