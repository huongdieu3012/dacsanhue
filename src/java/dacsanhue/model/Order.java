package dacsanhue.model;
public class Order{private int id;private String customerName,phone,address,status,createdAt,paymentMethod;private long total;
public Order(int id,String n,String p,String a,long t,String s,String c){this.id=id;customerName=n;phone=p;address=a;total=t;status=s;createdAt=c;}
public int getId(){return id;}public String getCustomerName(){return customerName;}public String getPhone(){return phone;}
public String getAddress(){return address;}public long getTotal(){return total;}public String getStatus(){return status;}
public String getCreatedAt(){return createdAt;}
public String getPaymentMethod(){return paymentMethod==null?"":paymentMethod;}
public void setPaymentMethod(String paymentMethod){this.paymentMethod=paymentMethod;}
public String getFormattedTotal(){return String.format("%,d đ",total).replace(',','.');}}
