package com.pagos.processor;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: FACTORY METHOD
 * Interfaz que define el contrato para procesar pagos
 */
public interface PaymentProcessor {
    /**
     * Procesa un pago
     * @param payment Datos del pago a procesar
     * @return Resultado de la transacción
     */
    TransactionResult processPayment(Payment payment);
        
    //Obtiene el nombre del procesador

    String getProcessorName();
}