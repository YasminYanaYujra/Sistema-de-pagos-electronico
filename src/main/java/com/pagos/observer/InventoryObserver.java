package com.pagos.observer;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;

/**
 * PATRÓN DE DISEÑO: OBSERVER 
 * Observador que actualiza el inventario cuando se procesa un pago
 */
public class InventoryObserver implements PaymentObserver {
    
    @Override
    public void onPaymentProcessed(Payment payment, TransactionResult result) {
        System.out.println("\n  [INVENTARIO] Actualizando stock");
        System.out.println("    > Producto: " + payment.getDescription());
        System.out.println("    > Reservando producto para envío");
        System.out.println("    > Actualizando disponibilidad en sistema");
        System.out.println("    > Estado: Inventario actualizado");
    }
}