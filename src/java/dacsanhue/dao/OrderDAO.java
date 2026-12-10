package dacsanhue.dao;
import java.sql.*;
public class OrderDAO {
 /** Luu don hang vao MySQL, tra ve ma don. Chua co MySQL thi tra ma tam de demo. */
 public int insert(String name,String phone,String address,long total){
  try(Connection c=DBConnection.getConnection();
      PreparedStatement ps=c.prepareStatement(
       "INSERT INTO don_hang(customer_name,phone,address,total) VALUES(?,?,?,?)",
       Statement.RETURN_GENERATED_KEYS)){
   ps.setString(1,name);ps.setString(2,phone);ps.setString(3,address);ps.setLong(4,total);
   ps.executeUpdate();
   try(ResultSet rs=ps.getGeneratedKeys()){ if(rs.next()) return rs.getInt(1); }
  }catch(Exception e){ /* demo khi chua co MySQL */ }
  return (int)(System.currentTimeMillis()%100000);
 }
}
