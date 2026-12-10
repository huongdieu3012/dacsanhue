# Đặc Sản Huế — JSP/Servlet thuần (bản Ant, package dacsanhue.*)

> Bản này dành cho project Ant `DacSan_Hue` trong NetBeans: KHÔNG có pom.xml.
> Thư mục `src/java` = Source Packages, thư mục `web` = Web Pages.
> Thêm thư viện bằng chuột phải Libraries > Add Library (JSTL, MySQL JDBC Driver).

# Đặc Sản Huế — JSP/Servlet thuần (Java nâng cao)

Đúng chuẩn môn học: **JSP + Servlet + JDBC/MySQL + MVC**, KHÔNG dùng Spring.
Chức năng: xem/tìm/lọc sản phẩm, giỏ hàng bằng Session, đặt hàng COD lưu MySQL,
đăng nhập quản trị (admin/admin123) thêm/xóa sản phẩm, chatbox AJAX trả lời tự động.

## Ứng dụng cần cài
1. **JDK 17 trở lên** — https://adoptium.net (Temurin 17 hoặc 21)
2. **Apache NetBeans** — https://netbeans.apache.org/download/ (Maven tích hợp sẵn)
3. **Apache Tomcat 10.1** — https://tomcat.apache.org/download-10.cgi
   (bắt buộc Tomcat 10.x vì project dùng jakarta.servlet; Tomcat 9 dùng javax sẽ lỗi)
4. **MySQL 8** hoặc **XAMPP** (có sẵn MySQL + phpMyAdmin) — https://www.apachefriends.org

## Các bước chạy trên NetBeans
1. Bật MySQL (XAMPP: Start MySQL), mở phpMyAdmin hoặc MySQL Workbench, chạy file `database.sql`.
2. Nếu MySQL của bạn có mật khẩu, mở `src/java/dacsanhue/dao/DBConnection.java` sửa `USER`/`PASS`.
   (XAMPP mặc định: user `root`, mật khẩu trống — giữ nguyên.)
3. Giải nén zip. NetBeans > File > Open Project > chọn thư mục `DacSan_Hue` (có `pom.xml`).
   Chờ Maven tải thư viện lần đầu (cần Internet).
4. Thêm Tomcat vào NetBeans: Tools > Servers > Add Server > Apache Tomcat or TomEE >
   chọn thư mục Tomcat 10.1 đã giải nén > Finish.
5. Chuột phải project > Properties > Run > chọn Server là Tomcat vừa thêm.
6. Bấm Run Project (F6). Trình duyệt mở: http://localhost:8080/DacSan_Hue/
7. Quản trị: http://localhost:8080/DacSan_Hue/admin (admin / admin123)

Lưu ý: nếu chưa cài/import MySQL, web vẫn chạy demo bằng dữ liệu mẫu dự phòng trong
`ProductDAO`; nhưng để chấm phần database thì hãy làm bước 1-2, khi đó mọi thao tác
đọc/ghi đều qua JDBC vào MySQL thật.

## Cấu trúc MVC để thuyết trình
- Model: `model/Product.java`, `model/CartItem.java`
- View: `src/main/webapp/views/*.jsp` (JSP + JSTL + EL, không viết Java trong JSP)
- Controller: `servlet/HomeServlet`, `CartServlet`, `CheckoutServlet`, `AdminServlet`, `ChatServlet`
- DAO: `dao/ProductDAO`, `dao/OrderDAO`, `dao/DBConnection` (JDBC, PreparedStatement chống SQL Injection)
- Filter: `filter/EncodingFilter` ép UTF-8
- Chatbox: `js/chat.js` dùng fetch (AJAX) POST tới `ChatServlet`, nhận JSON, không tải lại trang

## Câu hỏi thầy/cô hay hỏi
- JSP khác Servlet chỗ nào? Servlet là lớp Java xử lý logic (Controller); JSP là trang hiển thị (View), khi chạy được Tomcat biên dịch thành Servlet.
- forward khác sendRedirect? forward chuyển nội bộ phía server, giữ nguyên request; sendRedirect bảo trình duyệt gọi URL mới (dùng sau POST để tránh gửi lại form khi F5).
- Session dùng làm gì? Lưu giỏ hàng và trạng thái đăng nhập admin riêng cho từng người dùng.
- Vì sao dùng PreparedStatement? Truyền tham số an toàn, chống SQL Injection, thay vì nối chuỗi SQL.
- GET khác POST? GET lấy dữ liệu (xem trang, tìm kiếm); POST gửi dữ liệu thay đổi trạng thái (thêm giỏ, đặt hàng, chat).
- Chatbox có phải AI không? Không, trả lời theo từ khóa trong ChatServlet; hướng phát triển là nối API AI thật.
- @WebServlet để làm gì? Khai báo URL cho Servlet bằng annotation, thay cho cấu hình trong web.xml.
- JSTL/EL là gì? Thư viện thẻ (c:forEach, c:if) và cú pháp ${...} để JSP hiển thị dữ liệu mà không cần scriptlet Java.

## Lỗi hay gặp
- 404 khi mở trang: kiểm tra đúng địa chỉ có `/DacSan_Hue/` ở cuối, Tomcat đã Start chưa.
- Lỗi jakarta/javax: đang dùng Tomcat 9, đổi sang Tomcat 10.1.
- Lỗi kết nối MySQL: MySQL chưa bật, chưa chạy database.sql, hoặc sai mật khẩu trong DBConnection.
- Tiếng Việt bị lỗi font: kiểm tra EncodingFilter và pageEncoding="UTF-8" trong JSP.
