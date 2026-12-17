package dacsanhue.servlet;
import dacsanhue.dao.AdminDAO; import dacsanhue.model.User;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
/** Dang ky / dang nhap khach hang. */
@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  req.setAttribute("mode",req.getParameter("mode"));
  if("account".equals(req.getParameter("mode"))){
   if(req.getSession().getAttribute("userName")==null){
    resp.sendRedirect(req.getContextPath()+"/auth?mode=login"); return; }
   String name=(String)req.getSession().getAttribute("userName");
   java.util.List<dacsanhue.model.Order> mine=new java.util.ArrayList<>();
   for(dacsanhue.model.Order o:new AdminDAO().getOrders())
    if(name.equals(o.getCustomerName())) mine.add(o);
   req.setAttribute("myOrders",mine);
   req.getRequestDispatcher("/views/account.jsp").forward(req,resp); return;
  }
  req.getRequestDispatcher("/views/auth.jsp").forward(req,resp);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  String action=req.getParameter("action"); AdminDAO dao=new AdminDAO();
  if("register".equals(action)){
   if(!req.getParameter("password").equals(req.getParameter("confirmPassword"))){
    req.setAttribute("error","Mật khẩu nhập lại chưa khớp.");
    req.setAttribute("mode","register");
    req.getRequestDispatcher("/views/auth.jsp").forward(req,resp); return; }
   boolean ok=dao.registerUser(req.getParameter("name"),req.getParameter("phone"),
    req.getParameter("email"),req.getParameter("password"));
   if(ok){ req.getSession().setAttribute("userName",req.getParameter("name"));
    resp.sendRedirect(req.getContextPath()+"/home"); return; }
   req.setAttribute("error","Đăng ký thất bại, email có thể đã tồn tại.");
   req.setAttribute("mode","register");
  } else if("forgotPassword".equals(action)){
   boolean ok=dao.resetPassword(req.getParameter("email"),req.getParameter("phone"),
    req.getParameter("newPassword"));
   req.setAttribute(ok?"success":"error",ok?
    "Đặt lại mật khẩu thành công. Bạn đăng nhập bằng mật khẩu mới nhé.":
    "Email hoặc số điện thoại chưa đúng với tài khoản đã đăng ký.");
   req.setAttribute("mode",ok?"login":"forgot");
   req.getRequestDispatcher("/views/auth.jsp").forward(req,resp); return;
  } else if("login".equals(action)){
   if("admin".equals(req.getParameter("email"))){
    if("admin".equals(req.getParameter("email")) && "admin123".equals(req.getParameter("password"))){
     req.getSession().setAttribute("admin",true);
     req.getSession().setAttribute("userName","Quản trị viên");
     resp.sendRedirect(req.getContextPath()+"/admin"); return; }
    req.setAttribute("error","Email hoặc mật khẩu không đúng.");
    req.setAttribute("mode","login");
    req.getRequestDispatcher("/views/auth.jsp").forward(req,resp); return;
   }
   User u=dao.loginUser(req.getParameter("email"),req.getParameter("password"));
   if(u!=null){ req.getSession().setAttribute("userName",u.getName());
    req.getSession().setAttribute("userEmail",u.getEmail());
    resp.sendRedirect(req.getContextPath()+"/home"); return; }
   req.setAttribute("error","Email hoặc mật khẩu không đúng.");
   req.setAttribute("mode","login");
  } else if("cancelOrder".equals(action)){
   String name=(String)req.getSession().getAttribute("userName");
   if(name!=null) dao.cancelOrder(Integer.parseInt(req.getParameter("id")),name);
   resp.sendRedirect(req.getContextPath()+"/auth?mode=account"); return;
  } else if("logout".equals(action)){
   req.getSession().invalidate();
   resp.sendRedirect(req.getContextPath()+"/home"); return;
  }
  req.getRequestDispatcher("/views/auth.jsp").forward(req,resp);
 }
}
