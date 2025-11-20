package com.pagos.decorator;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;
import com.pagos.processor.PaymentProcessor;

public class InsuranceDecorator extends PaymentProcessorDecorator {
    
    private double insuranceFee;
    
    public InsuranceDecorator(PaymentProcessor processor, double insuranceFee) {
        super(processor);
        this.insuranceFee = insuranceFee;
    }
    
    @Override
    public TransactionResult processPayment(Payment payment) {
        System.out.println("\n[DECORATOR] Aplicando seguro de protección");
        System.out.println("  - Costo del seguro: $" + insuranceFee);
        System.out.println("  - Protección contra fraude y devoluciones incluida");
        
        // PRIMERO: Procesar con el decorador envuelto
        TransactionResult result = wrappedProcessor.processPayment(payment);
        
        // LUEGO: Sumar el seguro al monto ya calculado
        double finalAmount = result.getFinalAmount() + insuranceFee;
        
        System.out.println("  - Monto total con seguro: $" + finalAmount);
        
        return new TransactionResult(
            result.isSuccess(),
            result.getMessage() + " (incluye seguro de protección)",
            result.getTransactionId(),
            finalAmount
        );
    }
    
    @Override
    public String getProcessorName() {
        return wrappedProcessor.getProcessorName() + " + Seguro";
    }
}