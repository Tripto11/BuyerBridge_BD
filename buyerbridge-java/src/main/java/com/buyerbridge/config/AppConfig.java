package com.buyerbridge.config;
import com.buyerbridge.model.*; import com.buyerbridge.repo.*;
import org.springframework.beans.factory.annotation.Value; import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*; import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.security.web.SecurityFilterChain;
import java.util.*;
@Configuration public class AppConfig{
 @Bean PasswordEncoder encoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService uds(UserRepo users){return email->users.findByEmail(email).map(u->User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.roleLabel().toUpperCase()).build()).orElseThrow(()->new UsernameNotFoundException(email));}
 @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{
  http.authorizeHttpRequests(a->a.requestMatchers("/","/products","/product/**","/login","/register","/css/**","/img/**","/rfqs").permitAll()
   .requestMatchers("/admin/**").hasRole("ADMIN").anyRequest().authenticated())
  .formLogin(f->f.loginPage("/login").usernameParameter("email").defaultSuccessUrl("/",true).permitAll())
  .logout(l->l.logoutSuccessUrl("/").permitAll());
  return http.build();}
 @Bean CommandLineRunner seed(SupplierRepo sup,ProductRepo prod,UserRepo users,PasswordEncoder enc,
   @Value("${app.admin.email:}")String adminEmail,@Value("${app.admin.password:}")String adminPass){
  return args->{
   if(!adminEmail.isBlank()&&!adminPass.isBlank()&&!users.existsByEmail(adminEmail))
     users.save(new Admin(adminEmail,enc.encode(adminPass),"Admin"));
   if(prod.count()>0)return;
   Supplier garments=sup.save(new Supplier("sales@dhakastitch.example","x","Dhaka Stitch","Dhaka Stitch Apparels","01","Gazipur","Fashion",2400));
   Supplier fish=sup.save(new Supplier("export@padmafish.example","x","Padma Fish","Padma Fish Exports","01","Chattogram","Fish & Seafood",380));
   Supplier food=sup.save(new Supplier("sales@bengalfood.example","x","Bengal Food","Bengal Food Ltd","01","Dhaka","Food & Agro",650));
   Supplier leather=sup.save(new Supplier("sales@dhakaleather.example","x","Dhaka Leather","Dhaka Leather House","01","Hazaribagh","Leather",420));
   Supplier home=sup.save(new Supplier("sales@homecraft.example","x","Home Craft","Home Craft BD","01","Dhaka","Home & Living",300));
   Supplier nativeG=sup.save(new Supplier("makers@nativegoods.example","x","Native Goods","Native Goods Makers","01","Jamalpur","Native Goods",1200));
   List<Product> ps=List.of(
    new Product("Organic Cotton T-Shirt 180 GSM","Fashion","tshirt.webp",2.4,"piece",3000,5.0,1240,50000,"Best Seller",garments,"Weight: 0.18 kg|Brand: Dhaka Stitch|Material: Organic cotton|Origin: Bangladesh|Customization: Logo print|Lead time: 45 days|HS Code: 6109","Combed organic cotton tee, bio-washed, S-XXL.",45),
    new Product("Premium Cotton Fleece Hoodie 320 GSM","Fashion","hoodie.webp",6.8,"piece",2000,4.9,860,32000,"Top Rated",garments,"Material: Cotton fleece|GSM: 320|Origin: Bangladesh|Lead time: 50 days","Warm brushed fleece hoodie.",50),
    new Product("Silk Scarf","Fashion","silk-scarf.webp",4.5,"piece",1000,4.8,430,12000,"Popular in Bangladesh",garments,"Material: Silk|Origin: Rajshahi, Bangladesh","Hand-finished silk scarf.",35),
    new Product("Handloom Saree / Wrap Shawl","Fashion","handloom-saree.webp",12,"piece",500,4.9,610,9000,"Popular in Bangladesh",nativeG,"Material: Handloom cotton|Origin: Tangail, Bangladesh","Traditional handloom weave.",40),
    new Product("Padma Ilish (Hilsa) Frozen","Fish & Seafood","ilish.webp",14.5,"kg",500,5.0,2100,80000,"Best Seller",fish,"Weight: 1 kg avg|Origin: Padma River, Bangladesh|Packaging: IQF frozen|HS Code: 0303","Premium Padma ilish, frozen export pack.",14),
    new Product("Black Tiger Shrimp Frozen","Fish & Seafood","shrimp.webp",9.8,"kg",1000,4.9,1750,65000,"Best Seller",fish,"Origin: Khulna, Bangladesh|Packaging: IQF|HS Code: 0306","Farm-raised black tiger shrimp.",14),
    new Product("Pangasius Fillet Frozen","Fish & Seafood","pangasius.webp",3.2,"kg",2000,4.7,540,40000,"Top Rated",fish,"Origin: Bangladesh|Packaging: IQF fillet","Boneless pangasius fillets.",14),
    new Product("Premium Miniket Rice","Food & Agro","rice.webp",0.85,"kg",25000,4.8,980,200000,"Best Seller",food,"Origin: Bangladesh|Packaging: 25/50 kg bag|HS Code: 1006","Polished miniket rice.",21),
    new Product("Sylhet Black Tea","Food & Agro","black-tea.webp",5.5,"kg",1000,4.9,720,30000,"Top Rated",food,"Origin: Sylhet, Bangladesh|Grade: BOP","Garden-fresh black tea.",21),
    new Product("Dried Mango Slices","Food & Agro","dried-mango.webp",7.2,"kg",500,4.8,390,15000,"Popular in Bangladesh",food,"Origin: Rajshahi, Bangladesh|No added colour","Sun-dried mango slices.",21),
    new Product("Leather Tote Bag","Leather","leather-tote.webp",18,"piece",500,4.9,660,11000,"Top Rated",leather,"Material: Full-grain leather|Origin: Dhaka, Bangladesh","Handcrafted leather tote.",40),
    new Product("Leather Derby Shoes","Leather","derby-shoe.webp",22,"pair",1000,4.8,520,14000,"Popular in Bangladesh",leather,"Material: Cow leather|Origin: Bangladesh","Export quality derby shoes.",45),
    new Product("Ceramic Dinnerware Set","Home & Living","dinner-set.webp",16,"set",1000,4.9,810,19000,"Best Seller",home,"Material: Stoneware ceramic|Origin: Bangladesh","16-piece dinner set.",35),
    new Product("Jute Rug Handwoven","Home & Living","jute-rug.webp",11,"piece",500,4.8,470,8000,"Popular in Bangladesh",home,"Material: Natural jute|Origin: Bangladesh","Hand-braided jute rug.",30),
    new Product("Bath Towel Cotton","Home & Living","bath-towel.webp",3.4,"piece",3000,4.7,350,45000,"Top Rated",home,"Material: Cotton terry|Origin: Bangladesh","Soft absorbent towel.",30),
    new Product("Nakshi Kantha Quilt","Native Goods","nakshi-kantha.webp",28,"piece",100,5.0,930,6000,"Best Seller",nativeG,"Material: Cotton, hand embroidery|Origin: Jamalpur, Bangladesh|Maker: Village women artisans","Hand-embroidered nakshi kantha by rural women makers.",45),
    new Product("Clay Terracotta Tea Set","Native Goods","clay-pottery.webp",9,"set",300,4.9,410,5000,"Popular in Bangladesh",nativeG,"Material: Terracotta clay|Origin: Bangladesh","Handmade clay tea set.",30),
    new Product("Shital Pati Mat","Native Goods","shital-pati.webp",8,"piece",300,4.8,280,4000,"Top Rated",nativeG,"Material: Murta cane|Origin: Sylhet, Bangladesh","Traditional cool mat, hand woven.",30),
    new Product("Jute Wall Hanging Tapestry","Native Goods","jute-wall-hanging.webp",13,"piece",200,4.8,260,3500,"Popular in Bangladesh",nativeG,"Material: Jute embroidery|Origin: Bangladesh","Embroidered wall hanging.",35),
    new Product("Cargo Vessel Charter","Home & Living","cargo-vessel.webp",3200000,"vessel",1,4.7,90,40,"Top Rated",fish,"Type: General cargo|Origin: Chattogram Port","Cargo vessel for bulk shipment.",60)
   );
   prod.saveAll(ps);
  };}
}
