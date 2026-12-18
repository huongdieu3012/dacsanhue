<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="vi"><head><meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1"><title>Huế Vị — Đặc Sản Huế</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head><body>
<header><div class="nav"><a class="logo" href="${pageContext.request.contextPath}/home"><span class="logoMark">H</span>Huế Vị</a>
<nav><a href="${pageContext.request.contextPath}/home#san-pham">Sản phẩm</a><a href="${pageContext.request.contextPath}/home#gioi-thieu">Giới thiệu</a>
<a href="${pageContext.request.contextPath}/home#faq">Hỏi đáp</a><a href="${pageContext.request.contextPath}/home#lien-he">Liên hệ</a>
<c:if test="${not empty sessionScope.admin}"><a href="${pageContext.request.contextPath}/admin">Quản trị</a></c:if>
<c:if test="${empty sessionScope.userName}">
<a href="${pageContext.request.contextPath}/auth?mode=login">Đăng nhập</a>
<a href="${pageContext.request.contextPath}/auth?mode=register">Đăng ký</a></c:if>
<c:if test="${not empty sessionScope.userName}">
<a href="${pageContext.request.contextPath}/auth?mode=account">Tài khoản (${sessionScope.userName})</a>
<a href="#" onclick="document.getElementById('cartToast').classList.remove('show');document.getElementById('logoutForm').submit();return false;">Đăng xuất</a></c:if></nav>
<form id="logoutForm" method="post" action="${pageContext.request.contextPath}/auth" hidden>
<input type="hidden" name="action" value="logout"></form>
<button class="cartBtn" onclick="openCart()">Giỏ hàng
<c:if test="${cartCount>0}"><span class="cartBadge">${cartCount}</span></c:if></button></div></header>

<div class="hero"><div class="heroInner"><div class="heroText">
<span class="badge">Đặc sản cố đô Huế</span>
<h1>Hương vị <em>cố đô</em> trong từng món quà</h1>
<p>Huế Vị mang đến những đặc sản trứ danh của xứ Huế: mè xửng dẻo thơm, bánh bột lọc trong veo, tôm chua đậm đà và trà cung đình thanh mát.</p>
<div class="cta"><a href="#san-pham"><button class="gold">Khám phá sản phẩm</button></a>
<a href="#gioi-thieu"><button class="outline">Giới thiệu</button></a></div>
<div class="stats"><div><b>11+</b><span>Sản phẩm đặc sản</span></div>
<div><b>4/5</b><span>Đánh giá khách hàng</span></div><div><b>24/7</b><span>Chatbox tư vấn</span></div></div>
</div></div></div>

<section id="san-pham"><div class="wrap">
<h2 class="sectionTitle">Sản phẩm đặc sản</h2>
<p class="sectionSub">Những món quà quê đậm vị cố đô, được chọn lọc kỹ lưỡng và giao tận nhà trên toàn quốc.</p>
<form class="toolbar" method="get" action="${pageContext.request.contextPath}/home">
<input name="keyword" value="${keyword}" placeholder="Tìm mè xửng, tôm chua, bánh bột lọc...">
<select name="sort" onchange="this.form.submit()">
<option value="">Nổi bật nhất</option>
<option value="priceAsc" ${sort=='priceAsc'?'selected':''}>Giá thấp đến cao</option>
<option value="priceDesc" ${sort=='priceDesc'?'selected':''}>Giá cao đến thấp</option>
<option value="name" ${sort=='name'?'selected':''}>Tên A-Z</option></select>
<button>Tìm kiếm</button></form>
<div class="chips">
<a class="${empty param.categoryId?'active':''}" href="${pageContext.request.contextPath}/home#san-pham">Tất cả</a>
<c:forEach var="c" items="${categories}">
<a class="${param.categoryId==c.id?'active':''}" href="${pageContext.request.contextPath}/home?categoryId=${c.id}#san-pham">${c.name}</a>
</c:forEach></div>
<div class="grid"><c:forEach var="p" items="${products}">
<article class="card"><div class="thumb" onclick="showDetail(this)" data-name="${p.name}"
data-id="${p.id}" data-desc="${p.description}" data-price="${p.formattedPrice}" data-img="${p.image.startsWith('http')?p.image:pageContext.request.contextPath.concat('/').concat(p.image)}">
<img src="${p.image.startsWith('http')?p.image:pageContext.request.contextPath.concat('/').concat(p.image)}" alt="${p.name}">
<c:if test="${not empty p.badge}"><span class="pBadge ${p.badge=='Bán chạy'?'hot':''}">${p.badge}</span></c:if></div>
<div class="cardBody"><h3>${p.name}</h3><p>${p.description}</p>
<div class="priceRow"><span class="price">${p.formattedPrice}</span><span class="old">${p.oldPrice}</span></div>
<div class="actions"><button class="ghost" onclick="showDetail(this.closest('.card').querySelector('.thumb'))">Chi tiết</button>
<form class="addCartForm" method="post" action="${pageContext.request.contextPath}/cart"><input type="hidden" name="action" value="add">
<input type="hidden" name="back" value="home"><input type="hidden" name="id" value="${p.id}">
<button>Thêm vào giỏ</button></form></div></div></article></c:forEach></div>
<c:if test="${empty products}"><p class="empty">Không tìm thấy sản phẩm nào.</p></c:if>
</div></section>

<section id="gioi-thieu" style="background:var(--surface2)"><div class="wrap twoCol">
<img src="${pageContext.request.contextPath}/images/hero-hue.jpg" alt="Ngọ Môn Huế">
<div><h2 class="sectionTitle">Giới thiệu Huế Vị</h2>
<p style="color:var(--muted);line-height:1.7">Huế Vị là cửa hàng chuyên các món đặc sản trứ danh của xứ Huế.
Mỗi món ăn đều gợi nhớ hương vị cố đô: vị ngọt dẻo của mè xửng, vị chua cay của tôm chua,
sự thanh mát của trà cung đình và hạt sen bở thơm.</p>
<p style="color:var(--muted);line-height:1.7">Khách hàng có thể tìm kiếm, lọc danh mục, sắp xếp giá,
xem chi tiết, thêm vào giỏ, đặt hàng COD và trò chuyện với chatbox tư vấn ngay trên trang.</p></div>
</div></section>



<section class="whySection"><div class="wrap">
<span class="whyKicker">Về Huế Vị</span>
<h2 class="sectionTitle">Vì sao khách chọn đặc sản tại Huế Vị?</h2>
<div class="whyGrid">
<div class="whyCard"><div class="whyIcon">🛡️</div><h3>Nguồn gốc rõ ràng</h3>
<p>Danh mục gồm các món gắn với làng nghề và địa danh nổi tiếng của Huế như tôm chua Cầu Hai, hạt sen hồ Tịnh Tâm, chè hẻm Hùng Vương. Mỗi sản phẩm đều ghi rõ thành phần, cách dùng và hạn sử dụng.</p></div>
<div class="whyCard"><div class="whyIcon">🚚</div><h3>Đóng gói chuẩn đi xa</h3>
<p>Bánh và mắm được hút chân không, chèn xốp chống sốc. Đơn nội thành Huế giao trong 2 giờ, toàn quốc 2–4 ngày.</p></div>
<div class="whyCard"><div class="whyIcon">↩️</div><h3>Đổi trả trong 7 ngày</h3>
<p>Hàng lỗi do vận chuyển, rách bao bì hoặc sai món được đổi mới 100% hoặc hoàn tiền. Chỉ cần nhắn qua chatbox ở góc phải màn hình.</p></div>
</div></div></section>


<section id="faq"><div class="wrap"><h2 class="sectionTitle">Câu hỏi thường gặp</h2>
<details><summary>Phí giao hàng là bao nhiêu?</summary><p>Phí ship 30.000đ cho đơn dưới 300.000đ, miễn phí ship cho đơn từ 300.000đ.</p></details>
<details><summary>Thanh toán bằng cách nào?</summary><p>Shop hỗ trợ thanh toán tiền mặt khi nhận hàng (COD), chuyển khoản bằng mã QR và nhận hàng trực tiếp tại shop.</p></details>
<details><summary>Bảo quản đặc sản thế nào?</summary><p>Để nơi khô ráo, tránh nắng trực tiếp. Mắm và tôm chua nên để ngăn mát tủ lạnh sau khi mở.</p></details>
<details><summary>Thời gian giao hàng bao lâu?</summary><p>Shop giao hàng toàn quốc trong 2-4 ngày. Đơn từ 300.000đ được miễn phí ship.</p></details>
</div></section>

<section id="feedback"><div class="wrap"><div class="feedbackLayout">
<div class="feedbackCard">
<h2>Góp ý cho shop</h2>
<p class="sub">Ý kiến của bạn giúp Huế Vị phục vụ tốt hơn.</p>
<c:if test="${param.feedback=='ok'}"><p class="feedbackOk">Cảm ơn bạn đã gửi góp ý cho shop.</p></c:if>
<form class="feedbackForm" method="post" action="${pageContext.request.contextPath}/feedback">
<label>Tên của bạn</label>
<input name="customerName" placeholder="Tên của bạn" value="${sessionScope.userName}">
<label>Bạn hài lòng ở mức nào?</label>
<div class="starPick">
<label><input type="radio" name="rating" value="5" checked><span>★</span></label>
<label><input type="radio" name="rating" value="4"><span>★</span></label>
<label><input type="radio" name="rating" value="3"><span>★</span></label>
<label><input type="radio" name="rating" value="2"><span>★</span></label>
<label><input type="radio" name="rating" value="1"><span>★</span></label>
</div>
<label>Nội dung góp ý</label>
<textarea name="content" required rows="4" placeholder="Nội dung góp ý về sản phẩm, giao hàng, phục vụ..."></textarea>
<button>Gửi góp ý</button></form></div>
<div class="feedbackListCard">
<h2>Khách hàng nói gì</h2>
<p class="sub">Cảm nhận của khách hàng về sản phẩm và dịch vụ của Huế Vị.</p>
<div class="feedbackList">
<div class="feedbackItem"><div class="feedbackStars">★★★★★</div>
<p>“Mè xửng dẻo thơm, đóng gói đẹp, giao hàng nhanh.”</p><b>Chị Lan — Hà Nội</b></div>
<div class="feedbackItem"><div class="feedbackStars">★★★★☆</div>
<p>“Tôm chua đúng vị Huế, ăn với thịt luộc rất hợp.”</p><b>Anh Tuấn — Đà Nẵng</b></div>
<div class="feedbackItem"><div class="feedbackStars">★★★★★</div>
<p>“Chatbox trả lời nhanh, đặt hàng đơn giản.”</p><b>Chị Mai — TP. Hồ Chí Minh</b></div>
<c:forEach var="f" items="${feedbacks}">
<div class="feedbackItem"><div class="feedbackStars">${f.rating==5?'★★★★★':f.rating==4?'★★★★☆':f.rating==3?'★★★☆☆':f.rating==2?'★★☆☆☆':'★☆☆☆☆'}</div>
<p>“${f.content}”</p><b>${f.customerName}</b></div>
</c:forEach>
</div></div>
</div></div></section>
<footer id="lien-he"><div class="wrap"><div class="cols">
<div><h3>Huế Vị</h3><p>Đặc sản cố đô Huế, chọn lọc từ những làng nghề lâu đời và giao tận nhà trên toàn quốc.</p></div>
<div><h3>Liên kết</h3><p><a href="#san-pham">Sản phẩm</a><br><a href="#gioi-thieu">Giới thiệu</a><br><a href="#faq">Hỏi đáp</a></p></div>
<div><h3>Liên hệ</h3><p>Huế, Việt Nam<br>Hotline: 0900 000 000<br>Email: huevi@example.com</p></div>
</div><p style="margin-top:28px">© Huế Vị — Hương vị cố đô trong từng món quà</p></div></footer>

<div id="overlay" onclick="closeCart()"></div>
<aside id="drawer"><div class="drawerHead"><h2>🛒 Giỏ hàng</h2>
<button class="drawerClose" onclick="closeCart()">✕</button></div>
<div class="drawerBody">
<c:if test="${empty cartItems}"><p class="empty">Giỏ hàng trống.</p></c:if>
<c:forEach var="i" items="${cartItems}"><div class="cartItem">
<img src="${i.product.image.startsWith('http')?i.product.image:pageContext.request.contextPath.concat('/').concat(i.product.image)}" alt="${i.product.name}">
<div style="flex:1"><h4>${i.product.name}</h4>
<div class="cartItemRow"><span class="price">${i.subtotal}</span>
<div class="qtyBox">
<form method="post" action="${pageContext.request.contextPath}/cart"><input type="hidden" name="action" value="dec">
<input type="hidden" name="back" value="home"><input type="hidden" name="id" value="${i.product.id}"><button>−</button></form>
<b>${i.qty}</b>
<form method="post" action="${pageContext.request.contextPath}/cart"><input type="hidden" name="action" value="inc">
<input type="hidden" name="back" value="home"><input type="hidden" name="id" value="${i.product.id}"><button>+</button></form>
</div></div>
<div class="cartItemActions">
<form method="post" action="${pageContext.request.contextPath}/cart"><input type="hidden" name="action" value="remove">
<input type="hidden" name="back" value="home"><input type="hidden" name="id" value="${i.product.id}">
<button class="cartCancel">Huỷ ×</button></form>
<button class="cartEdit" onclick="closeCart()">Sửa</button>
</div></div></div></c:forEach></div>
<div class="drawerFoot">
<form class="voucherForm" method="post" action="${pageContext.request.contextPath}/cart">
<input type="hidden" name="action" value="applyVoucher"><input type="hidden" name="back" value="home">
<input name="code" placeholder="Mã voucher (thử HUEVI10)" value="${voucherCode}">
<button class="ghost">Áp dụng</button></form>
<c:if test="${not empty voucherMsg}"><p class="hint">${voucherMsg}</p></c:if>
<p><span>Tạm tính</span><b>${cartSubtotal}</b></p>
<p><span>Phí ship</span><b>${cartShip}</b></p>
<p><span>Giảm giá voucher</span><b>-${discount}</b></p>
<p class="hint">Miễn phí ship cho đơn từ 300.000đ</p>
<p class="grand"><span>Tiền hàng <small>${cartCount} món</small></span><span>${cartTotal}</span></p>
<div class="drawerBtns">
<button class="addMoreBtn" onclick="closeCart()">+ Thêm món</button>
<a class="payBtn" href="${pageContext.request.contextPath}/checkout">Thanh toán</a>
</div></div></aside>

<div class="modal" id="detailModal" onclick="if(event.target===this)this.style.display='none'">
<div class="modalCard"><button class="closeX" onclick="document.getElementById('detailModal').style.display='none'">✕</button>
<img id="dImg" alt=""><div class="modalBody"><h2 id="dName"></h2><p id="dDesc" style="color:var(--muted);line-height:1.6"></p>
<p class="price" id="dPrice"></p>
<h3>Đánh giá của khách hàng</h3><div id="dReviews"></div>
<h3>Viết đánh giá</h3>
<c:choose>
<c:when test="${canReview}">
<form class="form" method="post" action="${pageContext.request.contextPath}/review">
<input type="hidden" name="productId" id="dProductId">
<input value="${sessionScope.userName}" readonly>
<select name="rating"><option value="5">★★★★★ (5 sao)</option><option value="4">★★★★☆ (4 sao)</option>
<option value="3">★★★☆☆ (3 sao)</option><option value="2">★★☆☆☆ (2 sao)</option><option value="1">★☆☆☆☆ (1 sao)</option></select>
<input name="comment" required placeholder="Nhận xét của bạn về sản phẩm">
<button>Gửi đánh giá</button></form>
</c:when>
<c:when test="${empty sessionScope.userName}">
<p style="color:var(--muted)">Vui lòng đăng nhập và đặt hàng trước khi đánh giá.</p>
<a class="payBtn" href="${pageContext.request.contextPath}/auth?mode=login">Đăng nhập</a>
</c:when>
<c:otherwise>
<p style="color:var(--muted)">Bạn cần đặt hàng trước khi đánh giá sản phẩm.</p>
</c:otherwise>
</c:choose></div></div></div>
<div id="allReviews" hidden><c:forEach var="r" items="${reviews}">
<div class="reviewItem" data-product="${r.productId}"><b>${r.customerName}</b>
<span class="stars">${r.stars}</span><p>${r.comment}</p></div></c:forEach></div>

<div class="modal" id="checkoutModal" onclick="if(event.target===this)this.style.display='none'">
<div class="modalCard"><div class="modalBody"><h2>Thông tin đặt hàng</h2>
<form class="form" method="post" action="${pageContext.request.contextPath}/checkout">
<input type="hidden" name="total" value="${cartTotalValue}">
<input name="customerName" required placeholder="Họ tên">
<input name="phone" required placeholder="Số điện thoại">
<input name="address" required placeholder="Địa chỉ giao hàng">
<h3>Phương thức thanh toán</h3>
<label class="payOption"><input type="radio" name="paymentMethod" value="Cash" checked onchange="toggleQR()">
<span>💵 <b>Cash</b> — Thanh toán tiền mặt khi nhận hàng (COD)</span></label>
<label class="payOption"><input type="radio" name="paymentMethod" value="QR" onchange="toggleQR()">
<span>📱 <b>QR</b> — Quét mã QR chuyển khoản</span></label>
<div id="qrBox" hidden>
<img id="qrImg" alt="Mã QR thanh toán" width="220" height="220">
<p>Quét mã QR để thanh toán <b class="price">${cartTotal}</b><br>
Nội dung chuyển khoản: <b>HUEVI ${cartTotalValue}</b></p></div>
<p>Tổng thanh toán: <b class="price">${cartTotal}</b></p>
<button>Tiến hành đặt hàng</button></form></div></div></div>

<script>
async function openCart(){
 try{
  const res=await fetch('${pageContext.request.contextPath}/home');
  const doc=new DOMParser().parseFromString(await res.text(),'text/html');
  const fresh=doc.getElementById('drawer');
  if(fresh)document.getElementById('drawer').innerHTML=fresh.innerHTML;
 }catch(e){}
 document.getElementById('drawer').classList.add('open');
 document.getElementById('overlay').style.display='block';
}
function closeCart(){document.getElementById('drawer').classList.remove('open');document.getElementById('overlay').style.display='none';}
function openCheckout(){closeCart();document.getElementById('checkoutModal').style.display='flex';}
function showDetail(el){document.getElementById('dName').textContent=el.dataset.name;
document.getElementById('dDesc').textContent=el.dataset.desc;
document.getElementById('dPrice').textContent=el.dataset.price;
document.getElementById('dImg').src=el.dataset.img;
document.getElementById('dProductId').value=el.dataset.id;
const list=[...document.querySelectorAll('#allReviews .reviewItem')]
 .filter(r=>r.dataset.product===el.dataset.id);
document.getElementById('dReviews').innerHTML=list.length?
 list.map(r=>'<div class="reviewItem">'+r.innerHTML+'</div>').join(''):
 '<p style="color:var(--muted)">Chưa có đánh giá nào cho sản phẩm này.</p>';
document.getElementById('detailModal').style.display='flex';}
function toggleQR(){const qr=document.querySelector('input[name=paymentMethod]:checked').value==='QR';
document.getElementById('qrBox').hidden=!qr;
if(qr)document.getElementById('qrImg').src=
 'https://api.qrserver.com/v1/create-qr-code/?size=220x220&data='+
 encodeURIComponent('HUEVI thanh toan ${cartTotalValue} VND');}
if(new URLSearchParams(location.search).get('openCart'))openCart();
</script>

<div id="cartToast">Đã thêm vào giỏ hàng</div>
<c:if test="${not empty param.review}"><script>
(function(){
 const toast=document.getElementById('cartToast');
 toast.textContent='${param.review=='ok'?'Đã gửi đánh giá':param.review=='needLogin'?'Vui lòng đăng nhập và đặt hàng trước khi đánh giá':'Bạn cần đặt hàng trước khi đánh giá sản phẩm'}';
 toast.classList.add('show');
 setTimeout(function(){toast.classList.remove('show');},3000);
})();
</script></c:if>
<script>
document.querySelectorAll('.addCartForm').forEach(function(form){
 form.addEventListener('submit',async function(e){
  e.preventDefault();
  const data=new URLSearchParams(new FormData(form));
  data.append('ajax','1');
  const res=await fetch(form.getAttribute('action'),{method:'POST',
   headers:{'Content-Type':'application/x-www-form-urlencoded'},body:data});
  const result=await res.json();
  if(result.stockFull){
   const toast=document.getElementById('cartToast');
   toast.textContent='Sản phẩm đã hết hàng hoặc đã đạt số lượng tồn kho';
   clearTimeout(window.cartToastTimer);
   toast.classList.add('show');
   window.cartToastTimer=setTimeout(function(){toast.classList.remove('show');},3000);
   return;
  }
  if(result.loginRequired){
   const toast=document.getElementById('cartToast');
   toast.textContent='Vui lòng đăng nhập để thêm vào giỏ hàng';
   clearTimeout(window.cartToastTimer);
   toast.classList.add('show');
   setTimeout(function(){location.href='${pageContext.request.contextPath}/auth?mode=login';},3000);
   return;
  }
  let badge=document.querySelector('.cartBadge');
  if(!badge){badge=document.createElement('span');badge.className='cartBadge';
   document.querySelector('.cartBtn').appendChild(badge);}
  badge.textContent=result.count;
  const toast=document.getElementById('cartToast');
  toast.classList.add('show');
  clearTimeout(window.cartToastTimer);
  window.cartToastTimer=setTimeout(function(){toast.classList.remove('show');},2200);
 });
});
</script>
<c:choose><c:when test="${not empty sessionScope.admin}">
<button id="chatBtn" title="Trả lời tin nhắn khách hàng" onclick="location.href='${pageContext.request.contextPath}/admin#tinnhan'">✉️<span class="dot"></span></button>
</c:when><c:otherwise>
<button id="chatBtn" onclick="toggleChat()">💬<span class="dot"></span></button>
</c:otherwise></c:choose>
<c:if test="${empty sessionScope.admin}"><div id="chatBox"><div id="chatHead"><span class="avatar">H</span>
<div>Trợ lý Huế Vị<br><small style="font-weight:400">Thường trả lời ngay</small></div>
<span style="margin-left:auto;cursor:pointer" onclick="toggleChat()">✕</span></div>
<div id="chatMsgs"><div class="bot">Dạ chào bạn! Mình là trợ lý của Huế Vị. Bạn muốn hỏi giá, phí ship hay cách đặt hàng ạ?</div></div>
<div class="quick"><button onclick="quickAsk('Phí ship bao nhiêu?')">Phí ship?</button>
<button onclick="quickAsk('Mè xửng giá bao nhiêu?')">Giá mè xửng</button>
<button onclick="quickAsk('Cách đặt hàng như thế nào?')">Cách đặt hàng</button>
<button onclick="quickAsk('Thanh toán bằng cách nào?')">Thanh toán</button></div>
<div id="chatInput"><input id="chatText" placeholder="Nhập tin nhắn..." onkeydown="if(event.key==='Enter')sendChat()">
<button onclick="sendChat()">Gửi</button></div></div></c:if>
<script>const CTX="${pageContext.request.contextPath}";</script>
<script src="${pageContext.request.contextPath}/js/chat.js"></script>
</body></html>
