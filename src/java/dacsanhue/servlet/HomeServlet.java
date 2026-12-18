package dacsanhue.servlet;
import dacsanhue.dao.*;
import dacsanhue.model.Voucher;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException; import java.util.*; import dacsanhue.model.*;
@WebServlet(name="HomeServlet",urlPatterns={"/home",""})
public class HomeServlet extends HttpServlet {
 private final ProductDAO dao=new ProductDAO();
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  String keyword=req.getParameter("keyword");
  String category=req.getParameter("category");
  String categoryId=req.getParameter("categoryId");
  if(categoryId!=null && !categoryId.isBlank()){
   int id=Integer.parseInt(categoryId);
   for(Category c:new CategoryDAO().getAll())
    if(c.getId()==id) category=c.getName();
  }
  List<Product> products;
  if(keyword!=null && !keyword.isBlank()) products=dao.search(keyword);
  else if(category!=null && !category.isBlank()) products=dao.getByCategory(category);
  else products=dao.getAll();
  String sort=req.getParameter("sort");
  if("priceAsc".equals(sort)) products.sort(Comparator.comparingLong(Product::getPrice));
  else if("priceDesc".equals(sort)) products.sort(Comparator.comparingLong(Product::getPrice).reversed());
  else if("name".equals(sort)) products.sort(Comparator.comparing(Product::getName));
  req.setAttribute("products",products);
  req.setAttribute("keyword",keyword); req.setAttribute("category",category); req.setAttribute("sort",sort);
  Map<Integer,Integer> cart=(Map<Integer,Integer>)req.getSession().getAttribute("cart");
  List<CartItem> items=new ArrayList<>(); long total=0; int count=0;
  if(cart!=null) for(var e:cart.entrySet()){ Product pr=dao.getById(e.getKey());
   if(pr!=null){ CartItem i=new CartItem(pr,e.getValue()); items.add(i); total+=i.getSubtotalValue(); count+=e.getValue(); } }
  long ship=(total==0||total>=300000)?0:30000;
  req.setAttribute("cartItems",items); req.setAttribute("cartCount",count);
  req.setAttribute("cartSubtotal",String.format("%,d đ",total).replace(',','.'));
  req.setAttribute("cartShip",ship==0?"Miễn phí":String.format("%,d đ",ship).replace(',','.'));
  req.setAttribute("cartTotal",String.format("%,d đ",total+ship).replace(',','.'));
  Integer discountPercent=(Integer)req.getSession().getAttribute("discountPercent");
  long discount=discountPercent==null?0:total*discountPercent/100;
  req.setAttribute("discount",String.format("%,d đ",discount).replace(',','.'));
  req.setAttribute("voucherCode",req.getSession().getAttribute("voucherCode"));
  req.setAttribute("voucherMsg",req.getSession().getAttribute("voucherMsg"));
  req.getSession().removeAttribute("voucherMsg");
  req.setAttribute("cartTotal",String.format("%,d đ",total+ship-discount).replace(',','.'));
  req.setAttribute("cartTotalValue",total+ship-discount);
  String userName=(String)req.getSession().getAttribute("userName");
  req.setAttribute("canReview",userName!=null&&new AdminDAO().hasOrder(userName));
  req.setAttribute("reviews",new AdminDAO().getReviews());
  req.setAttribute("feedbacks",new AdminDAO().getFeedbacks());
  req.setAttribute("categories",new CategoryDAO().getAll());
  req.getRequestDispatcher("/views/home.jsp").forward(req,resp);
 }
}
