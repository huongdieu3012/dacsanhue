package dacsanhue.servlet;
import dacsanhue.dao.OrderDAO;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  java.util.Map<Integer,Integer> cart=(java.util.Map<Integer,Integer>)req.getSession().getAttribute("cart");
  java.util.List<dacsanhue.model.CartItem> items=new java.util.ArrayList<>();
  long total=0;
  if(cart!=null) for(java.util.Map.Entry<Integer,Integer> e:cart.entrySet()){
   dacsanhue.model.Product pr=new dacsanhue.dao.ProductDAO().getById(e.getKey());
   if(pr!=null){ items.add(new dacsanhue.model.CartItem(pr,e.getValue())); total+=pr.getPrice()*e.getValue(); } }
  long ship=items.isEmpty()||total>=300000?0:30000;
  Integer pct=(Integer)req.getSession().getAttribute("discountPercent");
  long discount=pct==null?0:total*pct/100;
  req.setAttribute("cartItems",items);
  req.setAttribute("cartSubtotal",String.format("%,d đ",total).replace(',','.'));
  req.setAttribute("cartShipping",ship==0?"Miễn phí":String.format("%,d đ",ship).replace(',','.'));
  req.setAttribute("discount",String.format("%,d đ",discount).replace(',','.'));
  req.setAttribute("cartTotal",String.format("%,d đ",total+ship-discount).replace(',','.'));
  req.setAttribute("cartTotalValue",total+ship-discount);
  req.setAttribute("cartShippingValue",ship);
  req.setAttribute("vouchers",new dacsanhue.dao.AdminDAO().getVouchers());
  req.setAttribute("voucherCode",req.getSession().getAttribute("voucherCode"));
  req.setAttribute("voucherMsg",req.getSession().getAttribute("voucherMsg"));
  req.getSession().removeAttribute("voucherMsg");
  req.getRequestDispatcher("/views/checkout.jsp").forward(req,resp);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  String name=req.getParameter("customerName");
  String phone=req.getParameter("phone");
  String address=req.getParameter("address");
  String fullAddress=address;
  if(req.getParameter("province")!=null)
   fullAddress=address+", "+req.getParameter("ward")+", "
    +req.getParameter("district")+", "+req.getParameter("province")
    +(req.getParameter("note")==null||req.getParameter("note").isBlank()?"":" (Ghi chú: "+req.getParameter("note")+")");
  address=fullAddress;
  long total=Long.parseLong(req.getParameter("total"));
  int orderId=new OrderDAO().insert(name,phone,address,total,req.getParameter("paymentMethod"));
  java.util.Map<Integer,Integer> cart=(java.util.Map<Integer,Integer>)req.getSession().getAttribute("cart");
  if(cart!=null) for(java.util.Map.Entry<Integer,Integer> e:cart.entrySet())
   new dacsanhue.dao.ProductDAO().decreaseStock(e.getKey(),e.getValue());
  new dacsanhue.dao.AdminDAO().insertUser(new dacsanhue.model.User(0,name,phone,"","Khách hàng"));
  req.getSession().removeAttribute("cart");
  req.getSession().removeAttribute("voucherCode");
  req.getSession().removeAttribute("discountPercent");
  req.setAttribute("paymentMethod",req.getParameter("paymentMethod"));
  req.setAttribute("orderId",orderId); req.setAttribute("customerName",name); req.setAttribute("phone",phone);
  req.getRequestDispatcher("/views/success.jsp").forward(req,resp);
 }
}
