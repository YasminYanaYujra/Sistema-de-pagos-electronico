package com.pagos.observer;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: OBSERVER 
 * Interfaz para observadores que son notificados cuando ocurre un pago
 */
public interface PaymentObserver {
    /**
     * Método llamado cuando se procesa un pago exitosamente
     * @param payment Datos del pago procesado
     * @param result Resultado de la transacción
     */
    void onPaymentProcessed(Payment payment, TransactionResult result);
}
