package com.buyerbridge.service;
import com.buyerbridge.model.*;import org.springframework.stereotype.Service;
@Service public class EscrowService implements PaymentService{public String holdEscrow(TradeOrder o){return "Escrow held $"+o.getEscrowHeld()+" (30/40/30 milestone)";}public String releaseEscrow(TradeOrder o){return "Released after delivery confirmation";}}
