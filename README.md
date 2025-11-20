# Sistema de Procesamiento de Pagos Electrónicos

Sistema que procesa pagos electrónicos implementando patrones de diseño y principios SOLID.

## Patrones Implementados

### 1. Factory Method (Creacional)
**Ubicación:** `processor/PaymentProcessorFactory.java`
Crea diferentes tipos de procesadores de pago sin que el cliente conozca las clases concretas.

**Métodos clave:**
- `createProcessor(ProcessorType type)` - Crea el procesador apropiado

**Ejemplo:**

- PaymentProcessor processor = PaymentProcessorFactory.createProcessor(ProcessorType.PAYPAL);

### 2. Decorator (Estructural)
**Ubicación:** `decorator/CommissionDecorator.java`, `InsuranceDecorator.java`, `CashbackDecorator.java`
Añade funcionalidades adicionales (comisiones, seguros, cashback) dinámicamente sin modificar el código base.

**Métodos clave:**
- `processPayment(Payment payment)` - Procesa el pago y aplica la funcionalidad adicional

**Ejemplo:**

processor = new CommissionDecorator(processor, 3.0);  // Agrega 3% comisión
processor = new InsuranceDecorator(processor, 5.0);   // Agrega $5 seguro

### 3. Observer (Comportamiento)
**Ubicación:** `observer/PaymentSubject.java`, `AccountingObserver.java`, `EmailNotificationObserver.java`

Notifica automáticamente a múltiples sistemas (contabilidad, email, inventario) cuando se procesa un pago.

**Métodos clave:**
- `addObserver(PaymentObserver observer)` - Registra un observador
- `notifyObservers(Payment, TransactionResult)` - Notifica a todos

**Ejemplo:**

subject.addObserver(new AccountingObserver());
subject.notifyObservers(payment, result);

## Principios SOLID

| Principio | Dónde se aplica |
|-----------|-----------------|
| **SRP** | Cada clase tiene una única responsabilidad (ej: `CommissionDecorator` solo calcula comisiones) |
| **OCP** | Abierto para extensión (nuevos procesadores/decoradores), cerrado para modificación |
| **LSP** | Cualquier `PaymentProcessor` puede sustituir a otro sin romper el código |
| **ISP** | Interfaces específicas (`PaymentProcessor`, `PaymentObserver`) |
| **DIP** | Dependemos de interfaces, no de clases concretas |

---

## Estructura
```
src/main/java/com/pagos/
├── Main.java              - Punto de entrada
├── model/                 - Entidades (Payment, TransactionResult)
├── processor/             - Factory Method (3 procesadores + factory)
├── decorator/             - Decorator (3 decoradores)
└── observer/              - Observer (3 observers + subject)
```