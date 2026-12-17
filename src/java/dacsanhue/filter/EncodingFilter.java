package dacsanhue.filter;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebFilter; import java.io.IOException;
/** Filter: ep UTF-8 cho moi request/response de tieng Viet khong bi loi font. */
@WebFilter("/*")
public class EncodingFilter implements Filter {
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)
  throws IOException,ServletException {
  req.setCharacterEncoding("UTF-8"); res.setCharacterEncoding("UTF-8");
  chain.doFilter(req,res);
 }
}