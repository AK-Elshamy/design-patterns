# Observer Pattern in Java

## 1. Definition & Core Intent
The **Observer Pattern** defines a one-to-many dependency between objects so that when one object (**Subject / Observable**) changes state, all its dependents (**Observers**) are notified and updated automatically.

- **Design Principle:** Strive for **loosely coupled** designs between objects that interact.
- The Subject only knows that Observers implement a common interface (`WeatherObserver`). It knows nothing about their concrete classes or internal logic.

---

## 2. Structure & Components
1. **Subject (`WeatherObservable`):** Interface defining `addObserver`, `removeObserver`, and `notifyObservers`.
2. **Concrete Subject (`WeatherData`):** Holds the state (`private` fields) and maintains a thread-safe collection of observers (`private final List<WeatherObserver>`).
3. **Observer (`WeatherObserver`):** Functional interface defining `update(WeatherEvent event)`.
4. **Concrete Observers:** Implement `WeatherObserver` and react to state changes (`CurrentConditionsDisplay`, `StatisticsDisplay`, `ForecastDisplay`).
5. **Immutable Event Object (`WeatherEvent`):** A Java `record` encapsulating the state snapshot passed during notification.

---

## 3. Modern Java Implementation Highlights
- **Immutable Event Payload (`record`):** Using `public record WeatherEvent(double temperature, double humidity, double pressure)` guarantees thread-safe, read-only snapshots and prevents breaking existing observers when new fields are added later.
- **Concurrency Safety (`CopyOnWriteArrayList`):** Prevents `ConcurrentModificationException` and skipped elements if an observer unsubscribes itself during `notifyObservers()` or across multiple threads.

---

## 4. Real-World Backend Equivalent (Spring Boot Events)
In production Spring Boot applications, manual observer management is replaced by Spring's built-in Event Bus:
- **Publisher:** `ApplicationEventPublisher.publishEvent(new OrderCreatedEvent(...))`
- **Listener:** `@EventListener` or `@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)`