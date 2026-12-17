package dacsanhue.model;
public class User{private int id;private String name,phone,email,role;
public User(int id,String n,String p,String e,String r){this.id=id;name=n;phone=p;email=e;role=r;}
public int getId(){return id;}public String getName(){return name;}public String getPhone(){return phone;}
public String getEmail(){return email;}public String getRole(){return role;}}