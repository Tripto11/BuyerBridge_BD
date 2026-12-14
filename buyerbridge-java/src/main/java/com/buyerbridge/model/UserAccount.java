package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity @Inheritance(strategy=InheritanceType.SINGLE_TABLE) @DiscriminatorColumn(name="role")
public abstract class UserAccount{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String email;
 private String password; private String name; private String company; private String phone; private String city;
 protected UserAccount(){}
 protected UserAccount(String e,String p,String n,String c,String ph,String ci){email=e;password=p;name=n;company=c;phone=ph;city=ci;}
 public Long getId(){return id;} public String getEmail(){return email;} public String getPassword(){return password;}
 public String getName(){return name;} public String getCompany(){return company;} public String getPhone(){return phone;} public String getCity(){return city;}
 public void setPassword(String p){password=p;}
 public abstract String roleLabel(); // Polymorphism
 public String notifyMessage(String m){return roleLabel()+": "+m;}
}
