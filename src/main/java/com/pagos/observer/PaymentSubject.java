package com.pagos.observer;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;
import java.util.ArrayList;
import java.util.List;

/**
 * PATRÓN DE DISEÑO: OBSERVER 
 * Clase que mantiene la lista de observadores y los notifica cuando ocurre un pago
 */
public class PaymentSubject {
    
    private List<PaymentObserver> observers = new ArrayList<>();
    
     // Registra un observador
    public void addObserver(PaymentObserver observer) {
        observers.add(observer);
        System.out.println("[OBSERVER] Observador registrado: " + observer.getClass().getSimpleName());
    }

     //Elimina un observador

    public void removeObserver(PaymentObserver observer) {
        observers.remove(observer);
        System.out.println("[OBSERVER] Observador eliminado: " + observer.getClass().getSimpleName());
    }

     //Notifica a todos los observadores sobre un pago procesado
    public void notifyObservers(Payment payment, TransactionResult result) {
        System.out.println("\n[OBSERVER] Notificando a " + observers.size() + " observador(es)...");
        for (PaymentObserver observer : observers) {
            observer.onPaymentProcessed(payment, result);
        }
    }
}