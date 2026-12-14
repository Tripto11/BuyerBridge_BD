package com.buyerbridge.service;
import com.buyerbridge.model.*;import org.springframework.stereotype.Service;
@Service public class AiReplyService{
 public String reply(String msg,Supplier s){
  String m=msg.toLowerCase();
  boolean bn=m.matches(".*[\u0980-\u09FF].*")||m.contains("dam")||m.contains("koto")||m.contains("ache");
  if(m.contains("price")||m.contains("dam")||m.contains("koto")) return bn?"Assalamu alaikum, dam product page e deya ache, MOQ onujayi best price quote-lock kore dibo. Quantity bolun.":"Hello, our best export price is listed on the product page. Tell me quantity and I will lock a quote for you.";
  if(m.contains("sample")) return bn?"Ji, sample pathano jabe courier e. Address din, sample charge bulk order e adjust hobe.":"Yes, we can courier a sample first. Share your address; sample cost adjusts in bulk order.";
  if(m.contains("ship")||m.contains("delivery")||m.contains("deliver")) return "We ship via Chattogram Port / air cargo. Tracking with ETA is visible in Orders after escrow payment.";
  if(m.contains("pay")||m.contains("escrow")) return "Payment is escrow-protected: 30% production, 40% shipment, 30% after you confirm delivery.";
  return bn?"Dhonnobad message er jonno. "+s.getCompany()+" theke bolchi, ki product lagbe bolun, dam/MOQ/sample shob janiye dibo.":"Thank you for messaging "+s.getCompany()+". Ask me about price, MOQ, sample or delivery.";
 }
}
