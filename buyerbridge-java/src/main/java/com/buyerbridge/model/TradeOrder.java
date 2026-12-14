package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity public class TradeOrder{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne private Buyer buyer; @ManyToOne private Product product; private int qty; private double total,escrowHeld;
 private String status="Escrow funded - production",tracking="Factory -> Chattogram Port -> buyer country",eta="25-35 days";
 protected TradeOrder(){} public TradeOrder(Buyer b,Product p,int q){buyer=b;product=p;qty=q;total=p.totalFor(q);escrowHeld=total;}
 public Long getId(){return id;} public Buyer getBuyer(){return buyer;} public Product getProduct(){return product;} public int getQty(){return qty;}
 public double getTotal(){return total;} public double getEscrowHeld(){return escrowHeld;} public String getStatus(){return status;}
 public String getTracking(){return tracking;} public String getEta(){return eta;} public void setStatus(String s){status=s;}
}
