package com.pagos.decorator;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;
import com.pagos.processor.PaymentProcessor;

/**
 * PATRÓN DE DISEÑO: DECORATOR 
 * Decorador que añade una comisión al procesamiento del pago
 */
public class CommissionDecorator extends PaymentProcessorDecorator {
    
    private double commissionPercentage;
    
    public CommissionDecorator(PaymentProcessor processor, double commissionPercentage) {
        super(processor);
        this.commissionPercentage = commissionPercentage;
    }
    
    @Override
    public TransactionResult processPayment(Payment payment) {
        System.out.println("\n[DECORATOR] Aplicando comisión del " + commissionPercentage + "%");
        
        // Calcula la comisión
        double commission = payment.getAmount() * (commissionPercentage / 100);
        double finalAmount = payment.getAmount() + commission;
        
        System.out.println("  - Monto original: $" + payment.getAmount());
        System.out.println("  - Comisión: $" + commission);
        System.out.println("  - Monto final: $" + finalAmount);
        
        // Procesa el pago con el procesador base
        TransactionResult result = wrappedProcessor.processPayment(payment);
        
        // Modifica el resultado para incluir la comisión
        return new TransactionResult(
            result.isSuccess(),
            result.getMessage() + " (incluye comisión " + commissionPercentage + "%)",
            result.getTransactionId(),
            finalAmount
        );
    }
    
    @Override
    public String getProcessorName() {
        return wrappedProcessor.getProcessorName() + " + Comisión";
    }
}