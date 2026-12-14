package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity public class Product{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name,category,image,unit,badge,specs,description; private double price,rating; private int moq,sold,reviews,leadDays;
 @ManyToOne private Supplier supplier;
 protected Product(){}
 public Product(String n,String cat,String img,double pr,String un,int mq,double rt,int rv,int sd,String bd,Supplier s,String sp,String d,int ld){name=n;category=cat;image=img;price=pr;unit=un;moq=mq;rating=rt;reviews=rv;sold=sd;badge=bd;supplier=s;specs=sp;description=d;leadDays=ld;}
 public Long getId(){return id;} public String getName(){return name;} public String getCategory(){return category;} public String getImage(){return image;}
 public double getPrice(){return price;} public String getUnit(){return unit;} public int getMoq(){return moq;} public double getRating(){return rating;}
 public int getReviews(){return reviews;} public int getSold(){return sold;} public String getBadge(){return badge;} public Supplier getSupplier(){return supplier;}
 public String getSpecs(){return specs;} public String getDescription(){return description;} public int getLeadDays(){return leadDays;}
 public double totalFor(int qty){return price*qty;} // Polymorphism-ready pricing
}
