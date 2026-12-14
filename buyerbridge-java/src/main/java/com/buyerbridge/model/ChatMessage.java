package com.buyerbridge.model;
import jakarta.persistence.*;
@Entity public class ChatMessage{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String senderEmail,supplierEmail,text; private boolean aiReply; private long createdAt=System.currentTimeMillis();
 protected ChatMessage(){} public ChatMessage(String s,String sup,String t,boolean ai){senderEmail=s;supplierEmail=sup;text=t;aiReply=ai;}
 public Long getId(){return id;} public String getSenderEmail(){return senderEmail;} public String getSupplierEmail(){return supplierEmail;}
 public String getText(){return text;} public boolean isAiReply(){return aiReply;} public long getCreatedAt(){return createdAt;}
}
