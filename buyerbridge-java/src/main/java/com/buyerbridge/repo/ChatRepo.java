package com.buyerbridge.repo;
import com.buyerbridge.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ChatRepo extends JpaRepository<ChatMessage,Long>{List<ChatMessage> findBySenderEmailOrSupplierEmailOrderByCreatedAtAsc(String a,String b);}
