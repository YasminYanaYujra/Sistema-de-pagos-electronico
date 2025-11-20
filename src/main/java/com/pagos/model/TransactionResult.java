package com.pagos.model;

 //Clase que representa el resultado de una transacción
 
public class TransactionResult {
    private boolean success;
    private String message;
    private String transactionId;
    private double finalAmount;

    public TransactionResult(boolean success, String message, String transactionId, double finalAmount) {
        this.success = success;
        this.message = message;
        this.transactionId = transactionId;
        this.finalAmount = finalAmount;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    @Override
    public String toString() {
        return String.format("Resultado[Exitoso=%s, ID=%s, Monto=%.2f, Mensaje=%s]",
            success, transactionId, finalAmount, message);
    }
}