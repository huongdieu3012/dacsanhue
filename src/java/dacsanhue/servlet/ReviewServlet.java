package dacsanhue.servlet;

import dacsanhue.dao.AdminDAO;
import dacsanhue.model.Review;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/review")
public class ReviewServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String customerName = (String) req.getSession().getAttribute("userName");
        if (customerName == null) {
            resp.sendRedirect(req.getContextPath() + "/home?review=needLogin#san-pham");
            return;
        }
        AdminDAO adminDao = new AdminDAO();
        if (!adminDao.hasOrder(customerName)) {
            resp.sendRedirect(req.getContextPath() + "/home?review=needOrder#san-pham");
            return;
        }
        int productId = Integer.parseInt(req.getParameter("productId"));
        int rating = Integer.parseInt(req.getParameter("rating"));
        if (rating < 1) rating = 1;
        if (rating > 5) rating = 5;
        adminDao.insertReview(new Review(0, productId, customerName, rating, req.getParameter("comment")));
        resp.sendRedirect(req.getContextPath() + "/home?review=ok#san-pham");
    }
}
