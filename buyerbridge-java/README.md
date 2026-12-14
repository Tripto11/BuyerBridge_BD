# BuyerBridge BD — Java Version

Bangladeshi exporters to global buyers: marketplace, category sections, product details + specifications, RFQ, in-app chat with AI auto-reply, cart, escrow orders, shipment tracking, Native Goods.

## Run locally
Requires Java 17 + Maven:
```
mvn spring-boot:run
```
Open http://localhost:8080 (uses embedded H2 by default).

## GitHub
1. Create repo `BuyerBridge_BD` on github.com
2. Upload the `buyerbridge-java` folder contents (or the folder itself)
3. Commit

## Railway hosting
1. railway.app -> New Project -> Deploy from GitHub repo -> choose BuyerBridge_BD
2. Settings -> Root Directory: `buyerbridge-java` (if folder uploaded) ; Port: 8080
3. + New -> Database -> MySQL
4. In the app service -> Variables, add:
   - `DB_URL` = `jdbc:mysql://${{MySQL.MYSQLHOST}}:${{MySQL.MYSQLPORT}}/${{MySQL.MYSQLDATABASE}}?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC`
   - `DB_USER` = `${{MySQL.MYSQLUSER}}`
   - `DB_PASS` = `${{MySQL.MYSQLPASSWORD}}`
   - `APP_ADMIN_EMAIL` = your admin email
   - `APP_ADMIN_PASSWORD` = your strong admin password (set only in Railway, never share)
   - `PORT` = `8080`
5. Deploy. Open the generated domain.

## OOP concepts in code
Class/Object (Supplier, Buyer, Product, TradeOrder), Encapsulation (private fields, escrow/password guarded), Inheritance (UserAccount -> Supplier/Buyer/Admin), Polymorphism (roleLabel()/notifyMessage() overridden, price calculation), Abstraction (PaymentService/EscrowService interface), Association (Supplier-Product, Buyer-Order, Order-Escrow/Shipment fields).
