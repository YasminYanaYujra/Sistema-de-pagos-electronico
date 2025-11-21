# Sistema de Procesamiento de Pagos Electrónicos

Sistema que procesa pagos electrónicos implementando patrones de diseño y principios SOLID.

## Patrones Implementados

### 1. Factory Method (Creacional)
**Ubicación:** `processor/PaymentProcessorFactory.java`

Crea diferentes tipos de procesadores de pago sin que el cliente conozca las clases concretas.

**Métodos clave:**
- `createProcessor(ProcessorType type)` - Crea el procesador apropiado

**Ejemplo:**
```java
PaymentProcessor processor = PaymentProcessorFactory.createProcessor(ProcessorType.PAYPAL);
```

### 2. Decorator (Estructural)
**Ubicación:** `decorator/CommissionDecorator.java`, `InsuranceDecorator.java`, `CashbackDecorator.java`

Añade funcionalidades adicionales (comisiones, seguros, cashback) dinámicamente sin modificar el código base.

**Métodos clave:**
- `processPayment(Payment payment)` - Procesa el pago y aplica la funcionalidad adicional

**Ejemplo:**
```java
processor = new CommissionDecorator(processor, 3.0);  // Agrega 3% comisión
processor = new InsuranceDecorator(processor, 5.0);   // Agrega $5 seguro
```

### 3. Observer (Comportamiento)
**Ubicación:** `observer/PaymentSubject.java`, `AccountingObserver.java`, `EmailNotificationObserver.java`

Notifica automáticamente a múltiples sistemas (contabilidad, email, inventario) cuando se procesa un pago.

**Métodos clave:**
- `addObserver(PaymentObserver observer)` - Registra un observador
- `notifyObservers(Payment, TransactionResult)` - Notifica a todos

**Ejemplo:**
```java
subject.addObserver(new AccountingObserver());
subject.notifyObservers(payment, result);
```

## Estructura
```
src/main/java/com/pagos/
├── decorator/             - Decorator (4 decoradores)
├── model/                 - Entidades (Payment, TransactionResult)
├── observer/              - Observer (4 observers + subject)
├── processor/             - Factory Method (4 procesadores + factory)
└── Main.java              - Punto de entrada
```