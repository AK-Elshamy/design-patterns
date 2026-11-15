# Strategy Pattern — Java Learning Example

This example demonstrates the **Strategy Pattern** with interchangeable payment behaviors.

> Educational example only. Real payment integrations require provider SDKs, secure handling of payment data, idempotency, error handling, and other production safeguards.

## 1. `PaymentStrategy.java`

```java
import java.math.BigDecimal;

// Strategy: a common abstraction for interchangeable payment behaviors.
// Every payment method provides its own implementation of pay().
public interface PaymentStrategy {

    void pay(BigDecimal amount);
}
```

## 2. `VisaPaymentStrategy.java`

```java
import java.math.BigDecimal;

// Concrete Strategy: contains the Visa-specific payment behavior.
public class VisaPaymentStrategy implements PaymentStrategy {

    @Override
    public void pay(BigDecimal amount) {
        // Replace this demonstration output with a real provider integration.
        System.out.println("Paid using Visa: " + amount);
    }
}
```

## 3. `PayPalPaymentStrategy.java`

```java
import java.math.BigDecimal;

// Concrete Strategy: contains the PayPal-specific payment behavior.
public class PayPalPaymentStrategy implements PaymentStrategy {

    @Override
    public void pay(BigDecimal amount) {
        // Replace this demonstration output with a real provider integration.
        System.out.println("Paid using PayPal: " + amount);
    }
}
```

## 4. `PaymentService.java`

```java
import java.math.BigDecimal;
import java.util.Objects;

// Context: uses a PaymentStrategy without knowing its concrete implementation.
public class PaymentService {

    private final PaymentStrategy paymentStrategy;

    // Constructor injection supplies the chosen strategy from outside.
    public PaymentService(PaymentStrategy paymentStrategy) {
        // Fail fast if the service is created without a strategy.
        this.paymentStrategy = Objects.requireNonNull(
                paymentStrategy,
                "Payment strategy must not be null"
        );
    }

    public void checkout(BigDecimal amount) {
        // Basic validation: the amount must be present and greater than zero.
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero"
            );
        }

        // Delegate the payment behavior to the selected strategy.
        // PaymentService does not need to know how Visa or PayPal works.
        paymentStrategy.pay(amount);
    }
}
```

## 5. `CheckoutController.java`

```java
import java.math.BigDecimal;

// Presentation layer example. In Spring Boot, this would be a REST controller.
public class CheckoutController {

    private final PaymentService paymentService;

    // Constructor injection keeps the controller independent of payment details.
    public CheckoutController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Example endpoint mapping: @PostMapping("/checkout")
    public void checkout(BigDecimal amount) {
        // The controller delegates business work to the service.
        paymentService.checkout(amount);
    }
}
```

## 6. Simple usage example

```java
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        // Choose Visa by injecting its strategy into the service.
        PaymentService visaService =
                new PaymentService(new VisaPaymentStrategy());

        visaService.checkout(new BigDecimal("100.00"));

        // A different service instance can use PayPal instead.
        PaymentService paypalService =
                new PaymentService(new PayPalPaymentStrategy());

        paypalService.checkout(new BigDecimal("75.50"));
    }
}
```

## What this example teaches

- `PaymentStrategy` defines the common contract.
- `VisaPaymentStrategy` and `PayPalPaymentStrategy` encapsulate different behaviors.
- `PaymentService` delegates behavior instead of implementing payment-specific logic.
- Constructor injection makes the chosen strategy explicit.
- Adding a new strategy does not require changing the `PaymentService` class, but the application still needs a way to select and provide that strategy.

## Important design note

This constructor-based example uses **one strategy per `PaymentService` instance**. If the customer chooses a payment method per checkout request, the service needs a strategy-selection mechanism—for example, a Spring-injected `Map<String, PaymentStrategy>` or a dedicated resolver/factory. Simply adding another implementation does not automatically make the existing service switch to it.
