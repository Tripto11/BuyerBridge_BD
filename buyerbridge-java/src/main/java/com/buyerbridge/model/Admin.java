package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity @DiscriminatorValue("ADMIN")
public class Admin extends UserAccount{protected Admin(){} public Admin(String e,String p,String n){super(e,p,n,"BuyerBridge BD","","Dhaka");}
 public String roleLabel(){return "Admin";}}
// Association: Product -> Supplier
