package com.buyerbridge.repo;
import com.buyerbridge.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface OrderRepo extends JpaRepository<TradeOrder,Long>{List<TradeOrder> findByBuyerEmail(String e);}
