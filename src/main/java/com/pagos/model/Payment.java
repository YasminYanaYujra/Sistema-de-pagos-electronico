package com.pagos.model;

 //Clase que representa un pago
 
public class Payment {
    private String paymentId;
    private double amount;
    private String currency;
    private String customerName;
    private String description;

    public Payment(String paymentId, double amount, String currency, String customerName, String description) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.currency = currency;
        this.customerName = customerName;
        this.description = description;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format("Pago[ID=%s, Monto=%.2f %s, Cliente=%s]", 
            paymentId, amount, currency, customerName);
    }
}