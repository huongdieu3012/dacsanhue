package dacsanhue.servlet;
import dacsanhue.dao.ProductDAO;
import dacsanhue.model.Product;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
/** Quan tri CRUD san pham. Dang nhap: admin / admin123 (luu trang thai trong Session). */
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
 private final ProductDAO dao=new ProductDAO();
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  if(req.getSession().getAttribute("admin")==null){
   req.getRequestDispatcher("/views/login.jsp").forward(req,resp); return; }
  req.setAttribute("products",dao.getAll());
  req.getRequestDispatcher("/views/admin.jsp").forward(req,resp);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  String action=req.getParameter("action");
  if("login".equals(action)){
   if("admin".equals(req.getParameter("username")) && "admin123".equals(req.getParameter("password")))
    req.getSession().setAttribute("admin",true);
  } else if(req.getSession().getAttribute("admin")==null){
   resp.sendRedirect(req.getContextPath()+"/admin"); return;
  } else if("add".equals(action)){
   Product p=new Product(0,req.getParameter("name"),req.getParameter("category"),
    Long.parseLong(req.getParameter("price")),req.getParameter("description"),
    req.getParameter("emoji"),Integer.parseInt(req.getParameter("stock")));
   dao.insert(p);
  } else if("delete".equals(action)){
   dao.delete(Integer.parseInt(req.getParameter("id")));
  } else if("logout".equals(action)){
   req.getSession().removeAttribute("admin");
  }
  resp.sendRedirect(req.getContextPath()+"/admin");
 }
}
