package dacsanhue.model;
public class Message{private int id;private String customerName,sender,message,createdAt;
public Message(int id,String c,String s,String m,String t){this.id=id;customerName=c;sender=s;message=m;createdAt=t;}
public int getId(){return id;}public String getCustomerName(){return customerName;}
public String getSender(){return sender;}public String getMessage(){return message;}
public String getCreatedAt(){return createdAt;}}