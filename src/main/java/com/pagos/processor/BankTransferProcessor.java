package com.pagos.processor;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: FACTORY METHOD 
 * Procesador para transferencias bancarias
 */
public class BankTransferProcessor implements PaymentProcessor {
    
    @Override
    public TransactionResult processPayment(Payment payment) {
        // Simulación de procesamiento de transferencia bancaria
        System.out.println("\n[TRANSFERENCIA] Procesando pago...");
        System.out.println("  - Validando cuenta bancaria");
        System.out.println("  - Verificando fondos disponibles");
        System.out.println("  - Ejecutando transferencia interbancaria");
        
        String transactionId = "BT-" + System.currentTimeMillis();
        
        return new TransactionResult(
            true,
            "Transferencia bancaria procesada exitosamente",
            transactionId,
            payment.getAmount()
        );
    }
    
    @Override
    public String getProcessorName() {
        return "Procesador Transferencia Bancaria";
    }
}