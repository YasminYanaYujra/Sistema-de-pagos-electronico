package com.pagos;

import com.pagos.model.Payment;
import com.pagos.model.TransactionResult;
import com.pagos.processor.PaymentProcessor;
import com.pagos.processor.PaymentProcessorFactory;
import com.pagos.processor.PaymentProcessorFactory.ProcessorType;
import com.pagos.decorator.CommissionDecorator;
import com.pagos.decorator.InsuranceDecorator;
import com.pagos.decorator.CashbackDecorator;
import com.pagos.observer.*;
import java.util.Scanner;

public class Main {
    
    private static Scanner scanner = new Scanner(System.in);
    private static PaymentSubject paymentSubject = new PaymentSubject();
    
    public static void main(String[] args) {
        mostrarEncabezado();
        configurarObservadores();
        procesarPago();
        scanner.close();
    }
    
    private static void mostrarEncabezado() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE PROCESAMIENTO DE PAGOS ELECTRÓNICOS         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
    }
    
    /**
     * PATRÓN OBSERVER: Configura los observadores que serán notificados
     * cuando se procese un pago.
     */
    private static void configurarObservadores() {
        System.out.println("[SISTEMA] Inicializando servicios de notificación...");
        paymentSubject.addObserver(new AccountingObserver());
        paymentSubject.addObserver(new EmailNotificationObserver());
        paymentSubject.addObserver(new InventoryObserver());
        System.out.println("[SISTEMA]  Servicios listos\n");
    }
    
    /**
     * Función principal que maneja todo el flujo de pago
     */
    private static void procesarPago() {
        // PASO 1: Capturar datos del pago
        Payment payment = capturarDatosPago();
        
        // PASO 2: FACTORY METHOD - Seleccionar método de pago
        PaymentProcessor processor = seleccionarMetodoPago();
        
        // PASO 3: DECORATOR - Agregar funcionalidades opcionales
        processor = agregarFuncionalidadesOpcionales(processor);
        
        // PASO 4: Procesar el pago
        System.out.println("\n" + "═".repeat(60));
        System.out.println("  PROCESANDO PAGO...");
        System.out.println("═".repeat(60));
        
        TransactionResult result = processor.processPayment(payment);
        
        // PASO 5: OBSERVER - Notificar automáticamente a todos los sistemas
        paymentSubject.notifyObservers(payment, result);
        
        // PASO 6: Mostrar resultado final
        mostrarResultadoFinal(result);
    }
    
    private static Payment capturarDatosPago() {
        System.out.println("┌─── DATOS DEL PAGO ────────────────────────────────────┐");
        
        System.out.print(  "│ Nombre del cliente: ");
        String nombre = scanner.nextLine();
        
        System.out.print(  "│ Monto a pagar: $");
        double monto = Double.parseDouble(scanner.nextLine());
        
        System.out.print(  "│ Descripción del producto/servicio: ");
        String descripcion = scanner.nextLine();
        
        System.out.println("└───────────────────────────────────────────────────────┘\n");
        
        String paymentId = "PAY-" + System.currentTimeMillis();
        return new Payment(paymentId, monto, "USD", nombre, descripcion);
    }
    
    /**
     * PATRÓN FACTORY METHOD:
     * El usuario selecciona el MÉTODO DE PAGO que desea usar.
     * El Factory crea el procesador apropiado INTERNAMENTE.
     */
    private static PaymentProcessor seleccionarMetodoPago() {
        System.out.println("┌─── MÉTODO DE PAGO ─────────────────────────────┐");
        System.out.println("│                                                │");
        System.out.println("│  1.  Tarjeta de Crédito/Débito                 │");
        System.out.println("│  2.   PayPal                                   │");
        System.out.println("│  3. Transferencia Bancaria                     │");
        System.out.println("│                                                │");
        System.out.println("└────────────────────────────────────────────────┘");
        System.out.print("Seleccione método de pago (1-3): ");
        
        int opcion = Integer.parseInt(scanner.nextLine());
        
        ProcessorType tipo;
        switch (opcion) {
            case 1:
                tipo = ProcessorType.CREDIT_CARD;
                System.out.println(" Método seleccionado: Tarjeta de Crédito\n");
                break;
            case 2:
                tipo = ProcessorType.PAYPAL;
                System.out.println(" Método seleccionado: PayPal\n");
                break;
            case 3:
                tipo = ProcessorType.BANK_TRANSFER;
                System.out.println(" Método seleccionado: Transferencia Bancaria\n");
                break;
            default:
                System.out.println(" Opción inválida. Usando Tarjeta de Crédito por defecto\n");
                tipo = ProcessorType.CREDIT_CARD;
        }
        
        // FACTORY METHOD crea el procesador apropiado
        return PaymentProcessorFactory.createProcessor(tipo);
    }
    
    /**
     * PATRÓN DECORATOR:
     * El usuario decide si quiere agregar funcionalidades opcionales.
     */
    private static PaymentProcessor agregarFuncionalidadesOpcionales(PaymentProcessor processor) {
        System.out.println("┌─── FUNCIONALIDADES ADICIONALES (Opcionales) ─────────┐");
        System.out.println("│                                                      │");
        
        // DECORATOR 1: CommissionDecorator (añade porcentaje de comisión)
        System.out.println("│     COMISIÓN POR SERVICIO                            │");
        System.out.println("│     Comisión por procesamiento: 3%                   │");
        System.out.println("│     (Común en plataformas de pago electrónico)       │");
        System.out.println("│                                                      │");
        System.out.print(  "│     ¿Aplicar comisión? (s/n): ");
        String respuestaComision = scanner.nextLine();
        
        if (respuestaComision.equalsIgnoreCase("s")) {
            processor = new CommissionDecorator(processor, 3.0);
            System.out.println("│      Comisión del 3% aplicada                     │");
        } else {
            System.out.println("│      Sin comisión adicional                       │");
        }
        
        System.out.println("│                                                       │");
        
        // DECORATOR 2: InsuranceDecorator (añade costo fijo de seguro)
        System.out.println("│      SEGURO DE PROTECCIÓN                             │");
        System.out.println("│     Protege tu compra contra fraudes y devoluciones   │");
        System.out.println("│     Costo: $5.00                                      │");
        System.out.println("│                                                       │");
        System.out.print("│     ¿Desea agregar seguro? (s/n): ");
        String respuestaSeguro = scanner.nextLine();
        
        if (respuestaSeguro.equalsIgnoreCase("s")) {
            processor = new InsuranceDecorator(processor, 5.0);
            System.out.println("│      Seguro agregado                              │");
        } else {
            System.out.println("│      Sin seguro                                   │");
        }
        
        System.out.println("│                                                       │");
        
        // DECORATOR 3: CashbackDecorator (añade beneficio de reembolso)
        System.out.println("│     CASHBACK (REEMBOLSO)                              │");
        System.out.println("│     Recibe el 2% del monto de vuelta                  │");
        System.out.println("│     Se acreditará en tu cuenta en 24-48 horas         │");
        System.out.println("│                                                       │");
        System.out.print(  "│     ¿Desea aplicar cashback? (s/n): ");
        String respuestaCashback = scanner.nextLine();
        
        if (respuestaCashback.equalsIgnoreCase("s")) {
            processor = new CashbackDecorator(processor, 2.0);
            System.out.println("│      Cashback activado                               │");
        } else {
            System.out.println("│      Sin cashback                                    │");
        }
        
        System.out.println(    "│                                                      │");
        System.out.println(    "└──────────────────────────────────────────────────────┘");
        
        return processor;
    }
     
    private static void mostrarResultadoFinal(TransactionResult result) {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("PAGO PROCESADO EXITOSAMENTE");
        System.out.println("═".repeat(60));
        System.out.println("  ID de Transacción: " + result.getTransactionId());
        System.out.println("  Monto Final: $" + String.format("%.2f", result.getFinalAmount()));
        System.out.println("  Estado: " + result.getMessage());
        System.out.println("═".repeat(60));
        System.out.println("\n Se ha enviado un comprobante a tu correo electrónico");
        System.out.println(" Recibirás una notificación cuando el producto sea enviado");
        System.out.println("\n¡Gracias por tu compra! \n");
    }
}