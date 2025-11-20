package com.pagos.decorator;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;
import com.pagos.processor.PaymentProcessor;

/**
 * PATRÓN DE DISEÑO: DECORATOR 
 * Clase base abstracta para decoradores de procesadores de pago
 * Permite añadir funcionalidades adicionales a los procesadores sin modificarlos 
 */
public abstract class PaymentProcessorDecorator implements PaymentProcessor {
    
    protected PaymentProcessor wrappedProcessor;
    
    public PaymentProcessorDecorator(PaymentProcessor processor) {
        this.wrappedProcessor = processor;
    }
    
    @Override
    public TransactionResult processPayment(Payment payment) {
        return wrappedProcessor.processPayment(payment);
    }
    
    @Override
    public String getProcessorName() {
        return wrappedProcessor.getProcessorName();
    }
}