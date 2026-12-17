package dacsanhue.model;
public class Product {
 private int id; private String name, category, description, emoji, imageUrl; private long price; private int stock;
 public Product() {}
 public Product(int id,String name,String category,long price,String description,String emoji,int stock){
  this.id=id;this.name=name;this.category=category;this.price=price;this.description=description;this.emoji=emoji;this.stock=stock; }
 public int getId(){return id;} public void setId(int v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public long getPrice(){return price;} public void setPrice(long v){price=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getEmoji(){return emoji;} public void setEmoji(String v){emoji=v;}
 public int getStock(){return stock;} public void setStock(int v){stock=v;}
 public String getFormattedPrice(){return String.format("%,d đ",price).replace(',','.');}
 public String getImageUrl(){return imageUrl;}
 public void setImageUrl(String v){imageUrl=v;}
 public String getImage(){
  if(imageUrl!=null&&!imageUrl.isBlank()) return imageUrl;
  switch(id){
   case 1: return "images/me-xung.jpg"; case 2: return "images/banh-bot-loc.jpg";
   case 3: return "images/tom-chua.jpg"; case 4: return "images/mam-ruoc.jpg";
   case 5: return "images/banh-beo.jpg"; case 6: return "images/che-hue.jpg";
   case 7: return "images/tra-cung-dinh.jpg"; case 8: return "images/hat-sen.jpg";
   case 9: return "images/banh-ep-kho.webp"; case 10: return "images/keo-cau.webp";
   case 11: return "images/tre-hue.webp";
   default: return "images/hero-hue.jpg"; } }
 public String getBadge(){ return id==1||id==3 ? "Bán chạy" : (id==2||id==7 ? "Giảm giá" : ""); }
 public String getOldPrice(){ long o=Math.round(price*1.25/1000)*1000;
  return String.format("%,d đ",o).replace(',','.'); }
}
