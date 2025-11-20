package com.pagos.processor;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: FACTORY METHOD 
 * Procesador para pagos con tarjeta de crédito
 */
public class CreditCardProcessor implements PaymentProcessor {
    
    @Override
    public TransactionResult processPayment(Payment payment) {
        // Simulación de procesamiento de tarjeta de crédito
        System.out.println("\n[TARJETA CREDITO] Procesando pago...");
        System.out.println("  - Validando número de tarjeta");
        System.out.println("  - Verificando fondos disponibles");
        System.out.println("  - Autorizando transacción con banco emisor");
        
        // Simulamos que el procesamiento es exitoso
        String transactionId = "CC-" + System.currentTimeMillis();
        
        return new TransactionResult(
            true,
            "Pago con tarjeta procesado exitosamente",
            transactionId,
            payment.getAmount()
        );
    }
    
    @Override
    public String getProcessorName() {
        return "Procesador Tarjeta de Crédito";
    }
}