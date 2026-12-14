package com.buyerbridge.repo;
import com.buyerbridge.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface UserRepo extends JpaRepository<UserAccount,Long>{Optional<UserAccount> findByEmail(String e); boolean existsByEmail(String e);}
