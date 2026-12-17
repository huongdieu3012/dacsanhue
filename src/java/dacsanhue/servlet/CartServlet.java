package dacsanhue.servlet;
import dacsanhue.dao.ProductDAO;
import dacsanhue.model.*;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException; import java.util.*;
@WebServlet("/cart")
public class CartServlet extends HttpServlet {
 private final ProductDAO dao=new ProductDAO();
 @SuppressWarnings("unchecked")
 private Map<Integer,Integer> cart(HttpServletRequest req){
  HttpSession s=req.getSession();
  Map<Integer,Integer> c=(Map<Integer,Integer>)s.getAttribute("cart");
  if(c==null){c=new LinkedHashMap<>();s.setAttribute("cart",c);} return c;
 }
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  List<CartItem> items=new ArrayList<>(); long total=0;
  for(var e:cart(req).entrySet()){
   Product p=dao.getById(e.getKey()); if(p==null) continue;
   CartItem i=new CartItem(p,e.getValue()); items.add(i); total+=i.getSubtotalValue();
  }
  long ship=(total==0||total>=300000)?0:30000;
  req.setAttribute("items",items); req.setAttribute("totalValue",total+ship);
  req.setAttribute("subtotal",String.format("%,d đ",total).replace(',','.'));
  req.setAttribute("ship",ship==0?"Miễn phí":String.format("%,d đ",ship).replace(',','.'));
  req.setAttribute("freeShipHint",total>=300000?"Bạn đã được miễn phí ship!":"Mua thêm "+String.format("%,d đ",300000-total).replace(',','.')+" để được miễn phí ship");
  req.setAttribute("total",String.format("%,d đ",total+ship).replace(',','.'));
  req.getRequestDispatcher("/views/cart.jsp").forward(req,resp);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  String action=req.getParameter("action");
  int id=req.getParameter("id")==null?0:Integer.parseInt(req.getParameter("id"));
  if("add".equals(action) && req.getSession().getAttribute("userName")==null){
   if("1".equals(req.getParameter("ajax"))){
    resp.setContentType("application/json;charset=UTF-8");
    resp.getWriter().write("{\"loginRequired\":true}");
   } else resp.sendRedirect(req.getContextPath()+"/auth?mode=login");
   return;
  }
  if("add".equals(action)) cart(req).merge(id,1,Integer::sum);
  else if("inc".equals(action)) cart(req).merge(id,1,Integer::sum);
  else if("dec".equals(action)){ int q=cart(req).getOrDefault(id,1)-1;
   if(q<=0) cart(req).remove(id); else cart(req).put(id,q); }
  else if("remove".equals(action)) cart(req).remove(id);
  else if("applyVoucher".equals(action)){
   dacsanhue.model.Voucher v=new dacsanhue.dao.AdminDAO().findVoucher(req.getParameter("code"));
   long subtotal=0;
   for(java.util.Map.Entry<Integer,Integer> e:cart(req).entrySet()){
    dacsanhue.model.Product pr=dao.getById(e.getKey());
    if(pr!=null) subtotal+=pr.getPrice()*e.getValue(); }
   if(v!=null && subtotal<v.getMinOrder()){
    req.getSession().setAttribute("voucherMsg",
     "Voucher "+v.getCode()+" áp dụng cho đơn từ "+v.getFormattedMinOrder());
   } else if(v!=null){ req.getSession().setAttribute("voucherCode",v.getCode());
    req.getSession().setAttribute("discountPercent",v.getDiscountPercent());
    req.getSession().setAttribute("voucherMsg","Đã áp dụng voucher "+v.getCode()+" giảm "+v.getDiscountPercent()+"%");
   } else req.getSession().setAttribute("voucherMsg","Voucher không hợp lệ hoặc đã hết lượt dùng");
  }
  if("1".equals(req.getParameter("ajax"))){
   int count=0;
   for(int q:cart(req).values()) count+=q;
   resp.setContentType("application/json;charset=UTF-8");
   resp.getWriter().write("{\"count\":"+count+"}");
   return;
  }
  String back=req.getParameter("back");
  resp.sendRedirect(req.getContextPath()+
   ("checkout".equals(back)?"/checkout":"home".equals(back)?"/home?openCart=1":"/cart"));
 }
}
