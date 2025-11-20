package com.pagos.observer;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: OBSERVER 
 * Observador que registra el pago en el sistema contable
 */
public class AccountingObserver implements PaymentObserver {
    
    @Override
    public void onPaymentProcessed(Payment payment, TransactionResult result) {
        System.out.println("\n  [CONTABILIDAD] Registrando transacción en el sistema contable");
        System.out.println("    > ID Transacción: " + result.getTransactionId());
        System.out.println("    > Monto: $" + result.getFinalAmount());
        System.out.println("    > Cuenta: Ingresos por ventas");
        System.out.println("    > Estado: Registrado");
    }
}