package dacsanhue.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
/** Chatbox: khach nhan tin duoc luu vao database de admin thay va tra loi,
 *  dong thoi bot tra loi tu dong theo tu khoa dua tren du lieu shop. */
@WebServlet("/chat")
public class ChatServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  String customer=(String)req.getSession().getAttribute("userName");
  if(customer==null) customer="Khách";
  int after=0; try{after=Integer.parseInt(req.getParameter("after"));}catch(Exception ignored){}
  StringBuilder json=new StringBuilder("[");
  for(dacsanhue.model.Message m:new dacsanhue.dao.AdminDAO().getAdminReplies(customer,after)){
   if(json.length()>1) json.append(",");
   json.append("{\"id\":").append(m.getId()).append(",\"message\":\"")
    .append(m.getMessage().replace("\\","\\\\").replace("\"","\\\"")).append("\"}"); }
  json.append("]");
  resp.setContentType("application/json;charset=UTF-8");
  resp.getWriter().write(json.toString());
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  String raw=req.getParameter("message");
  String customer=(String)req.getSession().getAttribute("userName");
  if(customer==null) customer="Khách";
  if(raw!=null&&!raw.isBlank())
   new dacsanhue.dao.AdminDAO().insertMessage(customer,"customer",raw);
  String msg=raw;
  if(msg==null) msg=""; msg=msg.toLowerCase();
  String reply;
  if(msg.contains("giá")||msg.contains("bao nhiêu")) reply="Giá từng món đã ghi rõ trên thẻ sản phẩm ạ. Mè xửng 35.000đ, tôm chua 120.000đ, trà cung đình 150.000đ.";
  else if(msg.contains("ship")||msg.contains("giao")) reply="Shop giao toàn quốc 2-4 ngày, phí 30.000đ, miễn phí ship cho đơn từ 300.000đ ạ.";
  else if(msg.contains("mè xửng")) reply="Mè xửng Huế 35.000đ/hộp, dẻo thơm vị mè và đậu phộng. Bạn bấm Thêm vào giỏ để đặt nhé!";
  else if(msg.contains("tôm chua")) reply="Tôm chua Huế 120.000đ/hũ, ăn với thịt luộc là đúng bài ạ.";
  else if(msg.contains("đặt")||msg.contains("mua")||msg.contains("thanh toán")) reply="Bạn chọn món, bấm Thêm vào giỏ, rồi điền tên, số điện thoại, địa chỉ ở trang giỏ hàng. Shop hỗ trợ thanh toán tiền mặt khi nhận hàng (COD), chuyển khoản bằng mã QR và nhận hàng trực tiếp tại shop ạ.";
  else if(msg.contains("chào")||msg.contains("hello")||msg.contains("hi")) reply="Dạ chào bạn! Mình là trợ lý của shop Đặc Sản Huế. Bạn muốn hỏi giá, phí ship hay cách đặt hàng ạ?";
  else reply="Dạ mình đã ghi nhận tin nhắn của bạn. Nội dung này shop sẽ trả lời sau, bạn vui lòng đợi admin phản hồi nhé.";
  resp.setContentType("application/json;charset=UTF-8");
  resp.getWriter().write("{\"reply\":\""+reply.replace("\\","\\\\").replace("\"","\\\"")+"\"}");
 }
}
