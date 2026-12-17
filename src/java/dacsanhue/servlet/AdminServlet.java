package dacsanhue.servlet;
import dacsanhue.dao.*; import dacsanhue.model.*;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
 private final ProductDAO dao=new ProductDAO();
 private final AdminDAO adminDao=new AdminDAO();
 private final CategoryDAO categoryDao=new CategoryDAO();
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  if(req.getSession().getAttribute("admin")==null){
   req.getRequestDispatcher("/views/login.jsp").forward(req,resp); return; }
  req.setAttribute("products",dao.getAll());
  req.setAttribute("orders",adminDao.getOrders());
  req.setAttribute("users",adminDao.getUsers());
  req.setAttribute("vouchers",adminDao.getVouchers());
  req.setAttribute("reviews",adminDao.getReviews());
  req.setAttribute("feedbacks",adminDao.getFeedbacks());
  req.setAttribute("categories",categoryDao.getAll());
  java.util.List<Message> allMessages=adminDao.getMessages();
  req.setAttribute("messages",allMessages);
  java.util.LinkedHashSet<String> chatCustomers=new java.util.LinkedHashSet<>();
  for(Message m:allMessages) chatCustomers.add(m.getCustomerName());
  req.setAttribute("chatCustomers",chatCustomers);
  String selectedChat=req.getParameter("chat");
  if(selectedChat==null&&!chatCustomers.isEmpty()) selectedChat=chatCustomers.iterator().next();
  req.setAttribute("selectedChat",selectedChat);
  java.util.List<Message> chatMessages=new java.util.ArrayList<>();
  for(Message m:allMessages) if(m.getCustomerName().equals(selectedChat)) chatMessages.add(m);
  req.setAttribute("chatMessages",chatMessages);
  long revenue=adminDao.getRevenue();
  req.setAttribute("revenue",String.format("%,d đ",revenue).replace(',','.'));
  req.setAttribute("orderCount",adminDao.getOrders().size());
  req.setAttribute("productCount",dao.getAll().size());
  req.setAttribute("userCount",adminDao.getUsers().size());
  req.getRequestDispatcher("/views/admin.jsp").forward(req,resp);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  String action=req.getParameter("action");
  if("login".equals(action)){
   if("admin".equals(req.getParameter("username")) && "admin123".equals(req.getParameter("password")))
    req.getSession().setAttribute("admin",true);
  } else if(req.getSession().getAttribute("admin")==null){
   resp.sendRedirect(req.getContextPath()+"/admin"); return;
  } else if("add".equals(action)||"updateProduct".equals(action)){
   int id="updateProduct".equals(action)?Integer.parseInt(req.getParameter("id")):0;
   Product p=new Product(id,req.getParameter("name"),req.getParameter("category"),
    Long.parseLong(req.getParameter("price")),req.getParameter("description"),
    req.getParameter("emoji")==null?"🎁":req.getParameter("emoji"),
    Integer.parseInt(req.getParameter("stock")));
   p.setImageUrl(req.getParameter("imageUrl"));
   if(id==0) dao.insert(p); else dao.update(p);
  } else if("delete".equals(action)){
   dao.delete(Integer.parseInt(req.getParameter("id")));
  } else if("orderStatus".equals(action)){
   adminDao.updateOrderStatus(Integer.parseInt(req.getParameter("id")),req.getParameter("status"));
  } else if("addUser".equals(action)){
   adminDao.insertUser(new User(0,req.getParameter("name"),req.getParameter("phone"),
    req.getParameter("email"),req.getParameter("role")));
  } else if("deleteUser".equals(action)){
   adminDao.deleteUser(Integer.parseInt(req.getParameter("id")));
  } else if("addVoucher".equals(action)){
   adminDao.insertVoucher(new Voucher(0,req.getParameter("code").toUpperCase(),
    Integer.parseInt(req.getParameter("discountPercent")),
    Integer.parseInt(req.getParameter("minOrder")),
    Integer.parseInt(req.getParameter("quantity")),req.getParameter("description")));
  } else if("deleteVoucher".equals(action)){
   adminDao.deleteVoucher(Integer.parseInt(req.getParameter("id")));
  } else if("deleteReview".equals(action)){
   adminDao.deleteReview(Integer.parseInt(req.getParameter("id")));
  } else if("addCategory".equals(action)){
   categoryDao.insert(new Category(0,req.getParameter("name"),req.getParameter("description")));
  } else if("updateCategory".equals(action)){
   categoryDao.update(new Category(Integer.parseInt(req.getParameter("id")),
    req.getParameter("name"),req.getParameter("description")));
  } else if("deleteCategory".equals(action)){
   categoryDao.delete(Integer.parseInt(req.getParameter("id")));
  } else if("replyMessage".equals(action)){
   adminDao.insertMessage(req.getParameter("customerName"),"admin",req.getParameter("message"));
  } else if("logout".equals(action)){
   req.getSession().removeAttribute("admin");
  }
  String tab=req.getParameter("tab");
  String chat=req.getParameter("customerName");
  resp.sendRedirect(req.getContextPath()+"/admin"
   +(chat==null?"":"?chat="+java.net.URLEncoder.encode(chat,java.nio.charset.StandardCharsets.UTF_8))
   +(tab==null?"":"#"+tab));
 }
}
