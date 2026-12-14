package com.buyerbridge.web;
import com.buyerbridge.model.*; import com.buyerbridge.repo.*; import com.buyerbridge.service.*;
import jakarta.servlet.http.HttpSession; import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import java.util.*;
@Controller public class MainController{
 private final ProductRepo products; private final SupplierRepo suppliers; private final UserRepo users;
 private final OrderRepo orders; private final RfqRepo rfqs; private final ChatRepo chats;
 private final PasswordEncoder enc; private final AiReplyService ai; private final PaymentService escrow;
 public MainController(ProductRepo p,SupplierRepo s,UserRepo u,OrderRepo o,RfqRepo r,ChatRepo c,PasswordEncoder e,AiReplyService a,PaymentService es){
  products=p;suppliers=s;users=u;orders=o;rfqs=r;chats=c;enc=e;ai=a;escrow=es;}
 static final List<String> CATS=List.of("Fashion","Fish & Seafood","Food & Agro","Leather","Home & Living","Native Goods");
 static final List<String[]> COUNTRIES=List.of(
  new String[]{"USA","us","country-usa.webp"},new String[]{"UK","gb","country-uk.webp"},new String[]{"Thailand","th","country-thailand.webp"},
  new String[]{"Malaysia","my","country-malaysia.webp"},new String[]{"Turkey","tr","country-turkey.webp"},new String[]{"Bangladesh","bd","country-bangladesh.webp"},
  new String[]{"China","cn","country-china.webp"},new String[]{"India","in","country-india.webp"},new String[]{"UAE","ae","country-uae.webp"},
  new String[]{"Germany","de","country-germany.webp"},new String[]{"Italy","it","country-italy.webp"},new String[]{"Japan","jp","country-japan.webp"},
  new String[]{"Canada","ca","country-canada.webp"},new String[]{"Australia","au","country-australia.webp"});
 private void common(Model m,Authentication auth){m.addAttribute("cats",CATS);m.addAttribute("countries",COUNTRIES);
  m.addAttribute("user",auth==null?null:users.findByEmail(auth.getName()).orElse(null));}
 @GetMapping("/") String home(Model m,Authentication a){common(m,a);
  Map<String,List<Product>> sections=new LinkedHashMap<>();
  for(String c:CATS)sections.put(c,products.findByCategory(c));
  m.addAttribute("sections",sections); m.addAttribute("suppliers",suppliers.findAll()); return "index";}
 @GetMapping("/products") String list(@RequestParam(required=false)String q,@RequestParam(required=false)String cat,Model m,Authentication a){
  common(m,a); List<Product> list;
  if(q!=null&&!q.isBlank()){String s=q.toLowerCase().contains("fish")?"Fish":q;list=products.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(s,s);}
  else if(cat!=null&&!cat.isBlank())list=products.findByCategory(cat); else list=products.findAll();
  m.addAttribute("products",list); m.addAttribute("q",q); m.addAttribute("cat",cat); return "products";}
 @GetMapping("/product/{id}") String detail(@PathVariable Long id,Model m,Authentication a){common(m,a);
  Product p=products.findById(id).orElseThrow(); m.addAttribute("p",p);
  List<String[]> specs=new ArrayList<>();
  for(String s:p.getSpecs().split("\\|")){String[] kv=s.split(":",2);specs.add(new String[]{kv[0].trim(),kv.length>1?kv[1].trim():""});}
  specs.add(new String[]{"MOQ",p.getMoq()+" "+p.getUnit()}); specs.add(new String[]{"Lead time",p.getLeadDays()+" days"});
  m.addAttribute("specs",specs); m.addAttribute("related",products.findByCategory(p.getCategory())); return "product";}
 @GetMapping("/login") String login(Model m,Authentication a){common(m,a);return "login";}
 @GetMapping("/register") String register(@RequestParam(defaultValue="buyer")String type,Model m,Authentication a){common(m,a);m.addAttribute("type",type);return "register";}
 @PostMapping("/register") String doRegister(@RequestParam String type,@RequestParam String name,@RequestParam String company,
   @RequestParam String email,@RequestParam String phone,@RequestParam String city,@RequestParam String password,
   @RequestParam(defaultValue="")String sector,@RequestParam(defaultValue="")String country,Model m,Authentication a){
  if(users.existsByEmail(email)){common(m,a);m.addAttribute("type",type);m.addAttribute("error","Email already registered. Please sign in.");return "register";}
  if("supplier".equals(type))users.save(new Supplier(email,enc.encode(password),name,company,phone,city,sector.isBlank()?"General":sector,100));
  else users.save(new Buyer(email,enc.encode(password),name,company,phone,city,country.isBlank()?"Bangladesh":country));
  return "redirect:/login?registered";}
 @SuppressWarnings("unchecked") private Map<Long,Integer> cart(HttpSession s){
  Map<Long,Integer> c=(Map<Long,Integer>)s.getAttribute("cart");
  if(c==null){c=new LinkedHashMap<>();s.setAttribute("cart",c);} return c;}
 @PostMapping("/cart/add") String addCart(@RequestParam Long productId,@RequestParam int qty,HttpSession s){
  Product p=products.findById(productId).orElseThrow();
  cart(s).merge(productId,Math.max(qty,p.getMoq()),Integer::sum); return "redirect:/cart";}
 @GetMapping("/cart") String cartPage(Model m,Authentication a,HttpSession s){common(m,a);
  List<Object[]> rows=new ArrayList<>(); double total=0;
  for(var e:cart(s).entrySet()){Product p=products.findById(e.getKey()).orElse(null);if(p==null)continue;
   rows.add(new Object[]{p,e.getValue(),p.totalFor(e.getValue())}); total+=p.totalFor(e.getValue());}
  m.addAttribute("rows",rows); m.addAttribute("total",total); return "cart";}
 @PostMapping("/orders/checkout") String checkout(Authentication a,HttpSession s,Model m){
  UserAccount u=users.findByEmail(a.getName()).orElseThrow();
  Buyer buyer=(u instanceof Buyer b)?b:null;
  if(buyer==null)return "redirect:/register?type=buyer";
  for(var e:cart(s).entrySet()){Product p=products.findById(e.getKey()).orElseThrow();
   TradeOrder o=orders.save(new TradeOrder(buyer,p,Math.max(e.getValue(),p.getMoq()))); escrow.holdEscrow(o);}
  cart(s).clear(); return "redirect:/orders";}
 @GetMapping("/orders") String myOrders(Model m,Authentication a){common(m,a);
  m.addAttribute("orders",orders.findByBuyerEmail(a.getName())); return "orders";}
 @GetMapping("/rfqs") String rfqList(Model m,Authentication a){common(m,a);m.addAttribute("rfqs",rfqs.findAll());return "rfqs";}
 @PostMapping("/rfqs") String postRfq(@RequestParam String title,@RequestParam String category,@RequestParam String details,
   @RequestParam int qty,@RequestParam double targetPrice,@RequestParam String country,Authentication a){
  UserAccount u=users.findByEmail(a.getName()).orElseThrow();
  if(!(u instanceof Buyer b))return "redirect:/register?type=buyer";
  rfqs.save(new Rfq(title,category,details,qty,targetPrice,country,b)); return "redirect:/rfqs";}
 @GetMapping("/chat") String chat(@RequestParam(required=false)String supplier,Model m,Authentication a){common(m,a);
  m.addAttribute("suppliers",suppliers.findAll()); m.addAttribute("supplier",supplier);
  m.addAttribute("messages",supplier==null?List.of():chats.findBySenderEmailOrSupplierEmailOrderByCreatedAtAsc(a.getName(),supplier)
    .stream().filter(x->x.getSenderEmail().equals(a.getName())||x.getSupplierEmail().equals(supplier)).toList());
  return "chat";}
 @PostMapping("/chat/send") String sendChat(@RequestParam String supplier,@RequestParam String text,Authentication a){
  chats.save(new ChatMessage(a.getName(),supplier,text,false));
  Supplier s=suppliers.findAll().stream().filter(x->x.getEmail().equals(supplier)).findFirst().orElse(null);
  if(s!=null)chats.save(new ChatMessage(supplier,a.getName(),ai.reply(text,s),true));
  return "redirect:/chat?supplier="+supplier;}
 @GetMapping("/admin") String admin(Model m,Authentication a){common(m,a);
  m.addAttribute("users",users.findAll()); m.addAttribute("orders",orders.findAll());
  m.addAttribute("products",products.findAll()); m.addAttribute("rfqs",rfqs.findAll()); return "admin";}
}
