package dacsanhue.model;
public class Review{private int id,productId,rating;private String customerName,comment;
public Review(int id,int pid,String n,int r,String c){this.id=id;productId=pid;customerName=n;rating=r;comment=c;}
public int getId(){return id;}public int getProductId(){return productId;}public String getCustomerName(){return customerName;}
public int getRating(){return rating;}public String getComment(){return comment;}
public String getStars(){return "★".repeat(rating)+"☆".repeat(5-rating);}}