package dacsanhue.model;
public class CartItem {
 private Product product; private int qty;
 public CartItem(Product p,int q){product=p;qty=q;}
 public Product getProduct(){return product;} public int getQty(){return qty;}
 public long getSubtotalValue(){return product.getPrice()*qty;}
 public String getSubtotal(){return String.format("%,d đ",getSubtotalValue()).replace(',','.');}
}