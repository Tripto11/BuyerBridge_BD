package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity @DiscriminatorValue("BUYER")
public class Buyer extends UserAccount{private String country; protected Buyer(){} public Buyer(String e,String p,String n,String c,String ph,String ci,String co){super(e,p,n,c,ph,ci);country=co;}
 public String roleLabel(){return "Buyer";} public String getCountry(){return country;}}
