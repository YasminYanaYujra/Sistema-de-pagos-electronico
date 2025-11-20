package com.pagos.processor;

/**
 * PATRÓN DE DISEÑO: FACTORY METHOD 
 * Fábrica que crea instancias de procesadores de pago según el tipo solicitado
 */
public class PaymentProcessorFactory {
    
    public enum ProcessorType {
        CREDIT_CARD,
        PAYPAL,
        BANK_TRANSFER
    }
    /**
     * Método Factory que crea el procesador apropiado
     * @param type Tipo de procesador requerido
     * @return Instancia del procesador solicitado
     */
    public static PaymentProcessor createProcessor(ProcessorType type) {
        switch (type) {
            case CREDIT_CARD:
                return new CreditCardProcessor();
            case PAYPAL:
                return new PayPalProcessor();
            case BANK_TRANSFER:
                return new BankTransferProcessor();
            default:
                throw new IllegalArgumentException("Tipo de procesador no soportado: " + type);
        }
    }
}