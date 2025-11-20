package com.pagos.decorator;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;
import com.pagos.processor.PaymentProcessor;

/**
 * PATRÓN DE DISEÑO: DECORATOR 
 * Decorador que aplica cashback (reembolso) al pago
 */
public class CashbackDecorator extends PaymentProcessorDecorator {
    
    private double cashbackPercentage;
    
    public CashbackDecorator(PaymentProcessor processor, double cashbackPercentage) {
        super(processor);
        this.cashbackPercentage = cashbackPercentage;
    }
    
    @Override
    public TransactionResult processPayment(Payment payment) {
        System.out.println("\n[DECORATOR] Aplicando cashback del " + cashbackPercentage + "%");
        
        // Calcula el cashback
        double cashback = payment.getAmount() * (cashbackPercentage / 100);
        
        System.out.println("  - Cashback ganado: $" + cashback);
        System.out.println("  - Será acreditado en su cuenta en 24-48 horas");
        
        // Procesa el pago con el procesador base
        TransactionResult result = wrappedProcessor.processPayment(payment);
        
        // El monto final es el mismo, pero se informa del cashback
        return new TransactionResult(
            result.isSuccess(),
            result.getMessage() + " (cashback de $" + cashback + " aplicado)",
            result.getTransactionId(),
            result.getFinalAmount()
        );
    }
    
    @Override
    public String getProcessorName() {
        return wrappedProcessor.getProcessorName() + " + Cashback";
    }
}