package dacsanhue.servlet;
import dacsanhue.dao.AdminDAO; import dacsanhue.model.Review;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
/** Khach gui danh gia cho tung san pham tu popup chi tiet. */
@WebServlet("/review")
public class ReviewServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  int productId=Integer.parseInt(req.getParameter("productId"));
  int rating=Integer.parseInt(req.getParameter("rating"));
  if(rating<1)rating=1; if(rating>5)rating=5;
  new AdminDAO().insertReview(new Review(0,productId,
   req.getParameter("customerName"),rating,req.getParameter("comment")));
  resp.sendRedirect(req.getContextPath()+"/home#san-pham");
 }
}