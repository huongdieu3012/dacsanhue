package dacsanhue.model;
public class Feedback{private int id,rating;private String customerName,content,createdAt;
public Feedback(int id,String n,int r,String c,String t){this.id=id;customerName=n;rating=r;content=c;createdAt=t;}
public int getId(){return id;}public String getCustomerName(){return customerName;}
public int getRating(){return rating;}public String getContent(){return content;}
public String getCreatedAt(){return createdAt;}}
