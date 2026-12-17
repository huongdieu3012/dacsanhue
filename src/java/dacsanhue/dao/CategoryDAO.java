package dacsanhue.dao;
import dacsanhue.model.Category;
import java.sql.*; import java.util.*;
/** Quan ly danh muc san pham, co du lieu du phong khi chua noi database. */
public class CategoryDAO {
 private static final List<Category> SAMPLE=new ArrayList<>(List.of(
  new Category(1,"Bánh Huế","Bánh bột lọc, bánh bèo và các loại bánh xứ Huế"),
  new Category(2,"Mắm & Chua","Tôm chua, mắm ruốc và đặc sản lên men"),
  new Category(3,"Chè & Trà","Chè Huế và trà cung đình"),
  new Category(4,"Quà Huế","Mè xửng, hạt sen và quà biếu đặc sản")));
 public List<Category> getAll(){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM categories ORDER BY id");
   ResultSet rs=ps.executeQuery()){
   List<Category> list=new ArrayList<>();
   while(rs.next()) list.add(new Category(rs.getInt("id"),rs.getString("name"),rs.getString("description")));
   return list.isEmpty()?SAMPLE:list;
  }catch(Exception e){ return SAMPLE; } }
 public void insert(Category cat){
  exec("INSERT INTO categories(name,description) VALUES(?,?)",cat.getName(),cat.getDescription());
  SAMPLE.add(cat); }
 public void update(Category cat){
  exec("UPDATE categories SET name=?,description=? WHERE id=?",
   cat.getName(),cat.getDescription(),cat.getId());
  SAMPLE.replaceAll(old->old.getId()==cat.getId()?cat:old); }
 public void delete(int id){
  exec("DELETE FROM categories WHERE id=?",id);
  SAMPLE.removeIf(c->c.getId()==id); }
 private void exec(String sql,Object... params){
  try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
   for(int i=0;i<params.length;i++) ps.setObject(i+1,params[i]);
   ps.executeUpdate();
  }catch(Exception ignored){} }
}
