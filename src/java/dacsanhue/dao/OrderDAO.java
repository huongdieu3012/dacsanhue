package dacsanhue.dao;
import java.sql.*;
public class OrderDAO {
 public int insert(String name,String phone,String address,long total,String paymentMethod){
  try(Connection c=DBConnection.getConnection();
      PreparedStatement ps=c.prepareStatement(
       "INSERT INTO don_hang(customer_name,phone,address,total,payment_method) VALUES(?,?,?,?,?)",
       Statement.RETURN_GENERATED_KEYS)){
   ps.setString(1,name);ps.setString(2,phone);ps.setString(3,address);ps.setLong(4,total);ps.setString(5,paymentMethod);
   ps.executeUpdate();
   try(ResultSet rs=ps.getGeneratedKeys()){ if(rs.next()) return rs.getInt(1); }
  }catch(Exception e){}
  return (int)(System.currentTimeMillis()%100000);
 }
}
