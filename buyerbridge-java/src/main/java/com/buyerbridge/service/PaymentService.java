package com.buyerbridge.service;
import com.buyerbridge.model.*;
public interface PaymentService{String holdEscrow(TradeOrder o);String releaseEscrow(TradeOrder o);}
