package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity @DiscriminatorValue("SUPPLIER")
public class Supplier extends UserAccount{private String sector;private int workers;private boolean verified=true;private double rating=4.8;
 protected Supplier(){} public Supplier(String e,String p,String n,String c,String ph,String ci,String s,int wk){super(e,p,n,c,ph,ci);sector=s;workers=wk;}
 public String roleLabel(){return "Supplier";} public String getSector(){return sector;} public int getWorkers(){return workers;}
 public boolean isVerified(){return verified;} public double getRating(){return rating;}}
