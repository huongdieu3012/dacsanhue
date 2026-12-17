package dacsanhue.dao;
import dacsanhue.model.Product;
import java.sql.*; import java.util.*;
/** DAO: toan bo truy van JDBC nam o day, Servlet khong viet SQL.
 *  Neu chua cai/import MySQL, web dung du lieu mau du phong de van demo duoc;
 *  khi MySQL san sang thi tu dong doc/ghi database that. */
public class ProductDAO {
 private static final List<Product> SAMPLE=new ArrayList<>(List.of(
  new Product(1,"Mè Xửng Huế","Quà Huế",35000,"Dẻo thơm vị mè, đậu phộng, đặc sản lâu đời của cố đô.","🍬",100),
  new Product(2,"Bánh Bột Lọc Huế","Bánh Huế",45000,"Bánh trong veo, nhân tôm thịt, chấm nước mắm cay ngọt.","🥟",80),
  new Product(3,"Tôm Chua Huế","Mắm & Chua",120000,"Tôm chua chua cay, ăn với thịt luộc và rau sống.","🦐",50),
  new Product(4,"Mắm Ruốc Huế","Mắm & Chua",65000,"Mắm ruốc đậm đà, nấu bún bò hoặc chấm xoài xanh.","🫙",70),
  new Product(5,"Bánh Bèo Huế","Bánh Huế",40000,"Bánh bèo chén mềm mịn, tôm cháy và mỡ hành thơm lừng.","🍽️",60),
  new Product(6,"Chè Huế Thập Cẩm","Chè & Trà",35000,"Chè thập cẩm ngọt thanh, đóng gói lạnh, giao nhanh trong ngày để giữ vị tươi.","🍧",70),
  new Product(7,"Trà Cung Đình Huế","Chè & Trà",150000,"Trà thảo dược thanh mát theo phong vị cung đình.","🍵",40),
  new Product(8,"Hạt Sen Huế","Quà Huế",180000,"Hạt sen bở thơm, nấu chè hoặc hầm gà đều ngon.","🌰",45),
  new Product(9,"Bánh Ép Khô Huế","Bánh Huế",45000,"Bánh ép khô giòn rụm, vị tôm thịt đậm đà, ăn vặt rất cuốn.","🫓",80),
  new Product(10,"Kẹo Cau Huế","Quà Huế",30000,"Kẹo cau dẻo thơm, ngọt thanh, món quà tuổi thơ của xứ Huế.","🍬",90),
  new Product(11,"Tré Huế","Mắm & Chua",85000,"Tré chua cay thơm riềng tỏi, ăn kèm rau sống và bánh tráng.","🫙",50)));
 private Product map(ResultSet rs) throws SQLException {
  Product product=new Product(rs.getInt("id"),rs.getString("name"),rs.getString("category"),
   rs.getLong("price"),rs.getString("description"),rs.getString("emoji"),rs.getInt("stock"));
  try{product.setImageUrl(rs.getString("image_url"));}catch(Exception ignored){}
  return product; }
 public List<Product> getAll(){
  try(Connection c=DBConnection.getConnection();
      PreparedStatement ps=c.prepareStatement("SELECT * FROM products ORDER BY id");
      ResultSet rs=ps.executeQuery()){
   List<Product> list=new ArrayList<>(); while(rs.next()) list.add(map(rs));
   return list.isEmpty()? new ArrayList<>(SAMPLE) : list;
  }catch(Exception e){ return new ArrayList<>(SAMPLE); }
 }
 public List<Product> search(String keyword){
  try(Connection c=DBConnection.getConnection();
      PreparedStatement ps=c.prepareStatement("SELECT * FROM products WHERE name LIKE ? ORDER BY id")){
   ps.setString(1,"%"+keyword+"%");
   try(ResultSet rs=ps.executeQuery()){ List<Product> l=new ArrayList<>(); while(rs.next())l.add(map(rs)); return l; }
  }catch(Exception e){
   String k=keyword.toLowerCase(); List<Product> l=new ArrayList<>();
   for(Product p:SAMPLE) if(p.getName().toLowerCase().contains(k)) l.add(p); return l; }
 }
 public List<Product> getByCategory(String category){
  try(Connection c=DBConnection.getConnection();
      PreparedStatement ps=c.prepareStatement("SELECT * FROM products WHERE category=? ORDER BY id")){
   ps.setString(1,category);
   try(ResultSet rs=ps.executeQuery()){ List<Product> l=new ArrayList<>(); while(rs.next())l.add(map(rs)); return l; }
  }catch(Exception e){
   List<Product> l=new ArrayList<>(); for(Product p:SAMPLE) if(p.getCategory().equals(category)) l.add(p); return l; }
 }
 public Product getById(int id){
  for(Product p:getAll()) if(p.getId()==id) return p; return null; }
 public void insert(Product p){
  try(Connection c=DBConnection.getConnection();
      PreparedStatement ps=c.prepareStatement("INSERT INTO products(name,category,price,description,emoji,stock,image_url) VALUES(?,?,?,?,?,?,?)")){
   ps.setString(1,p.getName());ps.setString(2,p.getCategory());ps.setLong(3,p.getPrice());
   ps.setString(4,p.getDescription());ps.setString(5,p.getEmoji());ps.setInt(6,p.getStock());ps.setString(7,p.getImageUrl());ps.executeUpdate();
  }catch(Exception e){ p.setId(SAMPLE.size()+1); SAMPLE.add(p); }
 }
 public void update(Product p){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("UPDATE products SET name=?,category=?,price=?,description=?,stock=?,image_url=? WHERE id=?")){
   ps.setString(1,p.getName()); ps.setString(2,p.getCategory()); ps.setLong(3,p.getPrice());
   ps.setString(4,p.getDescription()); ps.setInt(5,p.getStock()); ps.setInt(6,p.getId()); ps.executeUpdate();
  }catch(Exception ignored){}
  SAMPLE.replaceAll(old->old.getId()==p.getId()?p:old); }
 public void decreaseStock(int id,int qty){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("UPDATE products SET stock=GREATEST(stock-?,0) WHERE id=?")){
   ps.setInt(1,qty);ps.setInt(2,id);ps.executeUpdate();
  }catch(Exception e){}
 }
 public void delete(int id){
  try(Connection c=DBConnection.getConnection();
      PreparedStatement ps=c.prepareStatement("DELETE FROM products WHERE id=?")){
   ps.setInt(1,id); ps.executeUpdate();
  }catch(Exception e){ SAMPLE.removeIf(p->p.getId()==id); }
 }
}
