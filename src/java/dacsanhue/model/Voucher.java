package dacsanhue.model;
public class Voucher{private int id,discountPercent,minOrder,quantity;private String code,description;
public Voucher(int id,String c,int d,int m,int q,String desc){this.id=id;code=c;discountPercent=d;minOrder=m;quantity=q;description=desc;}
public int getId(){return id;}public String getCode(){return code;}public int getDiscountPercent(){return discountPercent;}
public int getMinOrder(){return minOrder;}public int getQuantity(){return quantity;}public String getDescription(){return description;}
public String getFormattedMinOrder(){return String.format("%,d đ",(long)minOrder).replace(',','.');}}