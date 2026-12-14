package com.buyerbridge.repo;
import com.buyerbridge.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface BuyerRepo extends JpaRepository<Buyer,Long>{}
