package dacsanhue.servlet;
import dacsanhue.dao.OrderDAO;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  String name=req.getParameter("customerName");
  String phone=req.getParameter("phone");
  String address=req.getParameter("address");
  long total=Long.parseLong(req.getParameter("total"));
  int orderId=new OrderDAO().insert(name,phone,address,total);
  req.getSession().removeAttribute("cart");
  req.setAttribute("orderId",orderId); req.setAttribute("customerName",name); req.setAttribute("phone",phone);
  req.getRequestDispatcher("/views/success.jsp").forward(req,resp);
 }
}
