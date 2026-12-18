package dacsanhue.dao;
import dacsanhue.model.*;
import java.sql.*; import java.util.*;
public class AdminDAO {
 private static final List<User> USERS=new ArrayList<>(List.of(
  new User(1,"Quản trị viên","0900000000","admin@huevi.vn","Admin"),
  new User(2,"Chị Lan","0912345678","lan@example.com","Khách hàng"),
  new User(3,"Anh Tuấn","0987654321","tuan@example.com","Khách hàng")));
 private static final List<Voucher> VOUCHERS=new ArrayList<>(List.of(
  new Voucher(1,"HUEVI10",10,200000,100,"Giảm 10% cho đơn từ 200.000đ"),
  new Voucher(2,"FREESHIP",5,300000,50,"Ưu đãi khách mua nhiều đặc sản"),
  new Voucher(3,"CODAO15",15,500000,30,"Giảm 15% cho đơn từ 500.000đ"),
  new Voucher(4,"HUE20",20,800000,20,"Giảm 20% cho đơn từ 800.000đ"),
  new Voucher(5,"CHAOHUE",10,150000,100,"Giảm 10% cho đơn từ 150.000đ")));
 private static final List<Review> REVIEWS=new ArrayList<>(List.of(
  new Review(1,1,"Chị Lan",5,"Mè xửng dẻo thơm, không quá ngọt, đóng gói đẹp."),
  new Review(2,1,"Anh Tuấn",4,"Ăn ngon, giao hàng nhanh, sẽ mua làm quà."),
  new Review(3,2,"Chị Mai",5,"Bánh bột lọc trong veo, nhân tôm thịt đậm đà."),
  new Review(4,3,"Anh Hùng",5,"Tôm chua đúng vị Huế, ăn với thịt luộc rất hợp."),
  new Review(5,4,"Chị Hoa",4,"Mắm ruốc thơm, nấu bún bò rất ngon."),
  new Review(6,5,"Chị Ngọc",5,"Bánh bèo mềm mịn, tôm cháy thơm lừng."),
  new Review(7,6,"Anh Nam",4,"Chè thập cẩm ngọt thanh, nhiều topping."),
  new Review(8,7,"Chị Thảo",5,"Trà cung đình thơm nhẹ, uống rất thư giãn."),
  new Review(9,8,"Anh Phúc",5,"Hạt sen bở thơm, nấu chè rất ngon.")));
 private static final List<Order> ORDERS=new ArrayList<>();
 private static final List<Message> MESSAGES=new ArrayList<>();
 private static final List<dacsanhue.model.Feedback> FEEDBACKS=new ArrayList<>();
 private static final Map<String,String[]> ACCOUNTS=new HashMap<>(Map.of(
  "demo@huevi.vn",new String[]{"Khách Demo","0900000000","123456"}));

 public List<Order> getOrders(){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM don_hang ORDER BY id DESC");
   ResultSet rs=ps.executeQuery()){
   List<Order> list=new ArrayList<>();
   while(rs.next()){ String st="Mới đặt"; try{st=rs.getString("status"); if(st==null)st="Mới đặt";}catch(Exception ignored){}
    Order o=new Order(rs.getInt("id"),rs.getString("customer_name"),rs.getString("phone"),
     rs.getString("address"),rs.getLong("total"),st,String.valueOf(rs.getTimestamp("created_at")));
    try{o.setPaymentMethod(rs.getString("payment_method"));}catch(Exception ignored){}
    list.add(o); }
   return list;
  }catch(Exception e){ return ORDERS; } }
 public void updateOrderStatus(int id,String status){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("UPDATE don_hang SET status=? WHERE id=?")){
   ps.setString(1,status); ps.setInt(2,id); ps.executeUpdate();
  }catch(Exception ignored){} }
 public void cancelOrder(int id,String customerName){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement(
    "UPDATE don_hang SET status='Đã hủy' WHERE id=? AND customer_name=? AND status='Mới đặt'")){
   ps.setInt(1,id);ps.setString(2,customerName);ps.executeUpdate();
  }catch(Exception e){}
 }
 public void insertFeedback(String name,int rating,String content){
  FEEDBACKS.add(0,new dacsanhue.model.Feedback(FEEDBACKS.size()+1,name,rating,content,""));
  exec("INSERT INTO feedbacks(customer_name,rating,content) VALUES(?,?,?)",
   name,String.valueOf(rating),content);
 }
 public java.util.List<dacsanhue.model.Feedback> getFeedbacks(){
  java.util.List<dacsanhue.model.Feedback> list=new java.util.ArrayList<>();
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM feedbacks ORDER BY id DESC");
   ResultSet rs=ps.executeQuery()){
   while(rs.next()) list.add(new dacsanhue.model.Feedback(rs.getInt("id"),
    rs.getString("customer_name"),rs.getInt("rating"),rs.getString("content"),
    String.valueOf(rs.getTimestamp("created_at"))));
  }catch(Exception e){}
  java.util.List<dacsanhue.model.Feedback> result=new java.util.ArrayList<>();
  for(dacsanhue.model.Feedback f:FEEDBACKS){
   boolean saved=false;
   for(dacsanhue.model.Feedback d:list){
    if(d.getCustomerName().equals(f.getCustomerName())
     &&d.getRating()==f.getRating()
     &&d.getContent().equals(f.getContent())){ saved=true; break; } }
   if(!saved) result.add(f); }
  result.addAll(list);
  return result;
 }
 public long getRevenue(){ return getOrders().stream().mapToLong(Order::getTotal).sum(); }
 public boolean hasOrder(String customerName){
  if(customerName==null||customerName.isBlank()) return false;
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement(
    "SELECT id FROM don_hang WHERE customer_name=? AND (status IS NULL OR status<>'Đã hủy') LIMIT 1")){
   ps.setString(1,customerName.trim());
   try(ResultSet rs=ps.executeQuery()){ return rs.next(); }
  }catch(Exception e){ return false; }
 }

 public List<User> getUsers(){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM users ORDER BY id");
   ResultSet rs=ps.executeQuery()){
   List<User> list=new ArrayList<>();
   while(rs.next()) list.add(new User(rs.getInt("id"),rs.getString("name"),rs.getString("phone"),
    rs.getString("email"),rs.getString("role")));
   return list.isEmpty()?USERS:list;
  }catch(Exception e){ return USERS; } }
 public void insertUser(User u){ exec("INSERT INTO users(name,phone,email,role) VALUES(?,?,?,?)",
  u.getName(),u.getPhone(),u.getEmail(),u.getRole()); USERS.add(u); }
 public void deleteUser(int id){ exec("DELETE FROM users WHERE id=?",id);
  USERS.removeIf(u->u.getId()==id); }

 public List<Voucher> getVouchers(){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM vouchers ORDER BY id");
   ResultSet rs=ps.executeQuery()){
   List<Voucher> list=new ArrayList<>();
   while(rs.next()) list.add(new Voucher(rs.getInt("id"),rs.getString("code"),
    rs.getInt("discount_percent"),rs.getInt("min_order"),rs.getInt("quantity"),rs.getString("description")));
   return list.isEmpty()?VOUCHERS:list;
  }catch(Exception e){ return VOUCHERS; } }
 public Voucher findVoucher(String code){
  if(code==null) return null;
  for(Voucher v:getVouchers()) if(v.getCode().equalsIgnoreCase(code.trim()) && v.getQuantity()>0) return v;
  return null; }
 public void insertVoucher(Voucher v){ exec("INSERT INTO vouchers(code,discount_percent,min_order,quantity,description) VALUES(?,?,?,?,?)",
  v.getCode(),v.getDiscountPercent(),v.getMinOrder(),v.getQuantity(),v.getDescription()); VOUCHERS.add(v); }
 public void deleteVoucher(int id){ exec("DELETE FROM vouchers WHERE id=?",id);
  VOUCHERS.removeIf(v->v.getId()==id); }

 public List<Review> getReviews(){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM reviews ORDER BY id DESC");
   ResultSet rs=ps.executeQuery()){
   List<Review> list=new ArrayList<>();
   while(rs.next()) list.add(new Review(rs.getInt("id"),rs.getInt("product_id"),
    rs.getString("customer_name"),rs.getInt("rating"),rs.getString("comment")));
   return list.isEmpty()?REVIEWS:list;
  }catch(Exception e){ return REVIEWS; } }
 public void insertReview(Review r){ exec("INSERT INTO reviews(product_id,customer_name,rating,comment) VALUES(?,?,?,?)",
  r.getProductId(),r.getCustomerName(),r.getRating(),r.getComment()); REVIEWS.add(0,r); }
 public void deleteReview(int id){ exec("DELETE FROM reviews WHERE id=?",id);
  REVIEWS.removeIf(r->r.getId()==id); }

 public boolean registerUser(String name,String phone,String email,String password){
  String key=email.trim().toLowerCase();
  if(ACCOUNTS.containsKey(key)) return false;
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT id FROM users WHERE LOWER(email)=?")){
   ps.setString(1,key);
   try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return false; }
  }catch(Exception e){}
  ACCOUNTS.put(key,new String[]{name,phone,password});
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("INSERT INTO users(name,phone,email,role,password) VALUES(?,?,?,'Khách hàng',?)")){
   ps.setString(1,name); ps.setString(2,phone); ps.setString(3,email); ps.setString(4,password);
   return ps.executeUpdate()>0;
  }catch(Exception e){ USERS.add(new User(USERS.size()+1,name,phone,email,"Khách hàng")); return true; } }
 public boolean resetPassword(String email,String phone,String newPassword){
  String key=email.trim().toLowerCase();
  String[] acc=ACCOUNTS.get(key);
  if(acc!=null&&acc[1].equals(phone)) acc[2]=newPassword;
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("UPDATE users SET password=? WHERE LOWER(email)=? AND phone=?")){
   ps.setString(1,newPassword);ps.setString(2,key);ps.setString(3,phone);
   return ps.executeUpdate()>0||(acc!=null&&acc[1].equals(phone));
  }catch(Exception e){ return acc!=null&&acc[1].equals(phone); } }
 public User loginUser(String email,String password){
  String[] acc=ACCOUNTS.get(email==null?"":email.trim().toLowerCase());
  if(acc!=null && acc[2].equals(password))
   return new User(0,acc[0],acc[1],email.trim().toLowerCase(),"Khách hàng");
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM users WHERE email=? AND password=?")){
   ps.setString(1,email); ps.setString(2,password);
   try(ResultSet rs=ps.executeQuery()){
    if(rs.next()) return new User(rs.getInt("id"),rs.getString("name"),rs.getString("phone"),
     rs.getString("email"),rs.getString("role")); }
  }catch(Exception ignored){}
  return null; }
 public void insertMessage(String customer,String sender,String message){
  exec("INSERT INTO messages(customer_name,sender,message) VALUES(?,?,?)",customer,sender,message);
  MESSAGES.add(new Message(MESSAGES.size()+1,customer,sender,message,"")); }
 public List<Message> getMessages(){
  try(Connection c=DBConnection.getConnection();
   PreparedStatement ps=c.prepareStatement("SELECT * FROM messages ORDER BY id");
   ResultSet rs=ps.executeQuery()){
   List<Message> list=new ArrayList<>();
   while(rs.next()) list.add(new Message(rs.getInt("id"),rs.getString("customer_name"),
    rs.getString("sender"),rs.getString("message"),String.valueOf(rs.getTimestamp("created_at"))));
   return list.isEmpty()?MESSAGES:list;
  }catch(Exception e){ return MESSAGES; } }
 public List<Message> getAdminReplies(String customer,int afterId){
  List<Message> list=new ArrayList<>();
  for(Message m:getMessages())
   if(m.getCustomerName().equals(customer)&&"admin".equals(m.getSender())&&m.getId()>afterId) list.add(m);
  return list; }
 private void exec(String sql,Object... params){
  try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
   for(int i=0;i<params.length;i++) ps.setObject(i+1,params[i]);
   ps.executeUpdate();
  }catch(Exception ignored){} }
}
