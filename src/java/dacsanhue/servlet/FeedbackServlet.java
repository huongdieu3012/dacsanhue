package dacsanhue.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
  String name=req.getParameter("customerName");
  if(name==null||name.isBlank()) name="Khách";
  int rating=5;
  try{rating=Integer.parseInt(req.getParameter("rating"));}catch(Exception e){}
  new dacsanhue.dao.AdminDAO().insertFeedback(name,rating,req.getParameter("content"));
  resp.sendRedirect(req.getContextPath()+"/home?feedback=ok#feedback");
 }
}
