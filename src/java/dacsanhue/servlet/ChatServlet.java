package dacsanhue.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
/** Chatbox: JavaScript goi POST /chat bang fetch (AJAX), Servlet tra JSON, khong tai lai trang.
 *  Tra loi tu dong theo tu khoa (chua phai AI). */
@WebServlet("/chat")
public class ChatServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  String msg=req.getParameter("message");
  if(msg==null) msg=""; msg=msg.toLowerCase();
  String reply;
  if(msg.contains("giá")||msg.contains("bao nhiêu")) reply="Giá từng món đã ghi rõ trên thẻ sản phẩm ạ. Mè xửng 35.000đ, tôm chua 120.000đ, trà cung đình 150.000đ.";
  else if(msg.contains("ship")||msg.contains("giao")) reply="Shop giao toàn quốc 2-4 ngày, phí 30.000đ, miễn phí ship cho đơn từ 300.000đ ạ.";
  else if(msg.contains("mè xửng")) reply="Mè xửng Huế 35.000đ/hộp, dẻo thơm vị mè và đậu phộng. Bạn bấm Thêm vào giỏ để đặt nhé!";
  else if(msg.contains("tôm chua")) reply="Tôm chua Huế 120.000đ/hũ, ăn với thịt luộc là đúng bài ạ.";
  else if(msg.contains("đặt")||msg.contains("mua")||msg.contains("thanh toán")) reply="Bạn chọn món, bấm Thêm vào giỏ, rồi điền tên, số điện thoại, địa chỉ ở trang giỏ hàng. Shop hỗ trợ COD ạ.";
  else if(msg.contains("chào")||msg.contains("hello")||msg.contains("hi")) reply="Dạ chào bạn! Mình là trợ lý của shop Đặc Sản Huế. Bạn muốn hỏi giá, phí ship hay cách đặt hàng ạ?";
  else reply="Dạ mình đã ghi nhận. Bạn có thể hỏi mình về giá, phí ship, mè xửng, tôm chua hoặc cách đặt hàng ạ.";
  resp.setContentType("application/json;charset=UTF-8");
  resp.getWriter().write("{\"reply\":\""+reply.replace("\\","\\\\").replace("\"","\\\"")+"\"}");
 }
}
