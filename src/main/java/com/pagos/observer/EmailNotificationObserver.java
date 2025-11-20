package com.pagos.observer;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: OBSERVER 
 * Observador que envía notificaciones por email al cliente
 */
public class EmailNotificationObserver implements PaymentObserver {
    
    @Override
    public void onPaymentProcessed(Payment payment, TransactionResult result) {
        System.out.println("\n  [EMAIL] Enviando confirmación al cliente");
        System.out.println("    > Para: " + payment.getCustomerName() + "@email.com");
        System.out.println("    > Asunto: Confirmación de pago - " + result.getTransactionId());
        System.out.println("    > Mensaje: Su pago de $" + result.getFinalAmount() + " ha sido procesado exitosamente");
        System.out.println("    > Estado: Email enviado");
    }
}