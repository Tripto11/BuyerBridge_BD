package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity public class Rfq{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String title,category,details,country; private int qty; private double targetPrice; @ManyToOne private Buyer buyer;
 protected Rfq(){} public Rfq(String t,String c,String d,int q,double tp,String co,Buyer b){title=t;category=c;details=d;qty=q;targetPrice=tp;country=co;buyer=b;}
 public Long getId(){return id;} public String getTitle(){return title;} public String getCategory(){return category;} public String getDetails(){return details;}
 public int getQty(){return qty;} public double getTargetPrice(){return targetPrice;} public String getCountry(){return country;} public Buyer getBuyer(){return buyer;}
}
