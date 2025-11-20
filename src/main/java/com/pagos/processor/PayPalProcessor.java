package com.pagos.processor;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: FACTORY METHOD 
 * Procesador para pagos con PayPal
 */
public class PayPalProcessor implements PaymentProcessor {
    
    @Override
    public TransactionResult processPayment(Payment payment) {
        // Simulación de procesamiento con PayPal
        System.out.println("\n[PAYPAL] Procesando pago...");
        System.out.println("  - Conectando con API de PayPal");
        System.out.println("  - Verificando cuenta PayPal del cliente");
        System.out.println("  - Autorizando transacción");
        
        String transactionId = "PP-" + System.currentTimeMillis();
        
        return new TransactionResult(
            true,
            "Pago con PayPal procesado exitosamente",
            transactionId,
            payment.getAmount()
        );
    }
    
    @Override
    public String getProcessorName() {
        return "Procesador PayPal";
    }
}
