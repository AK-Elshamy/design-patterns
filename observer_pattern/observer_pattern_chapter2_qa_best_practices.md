# Observer Pattern — Chapter 2 Q&A & Engineering Best Practices

## Q1: Push vs. Pull Model — Which one should we use?
- **Traditional Push:** `update(double temp, double humidity)` — rigid signature; adding a new parameter breaks all existing observer implementations.
- **Pull:** Observer queries the Subject via getters — creates tighter coupling and risks reading inconsistent state in multi-threaded environments.
- **Best Practice (Event Object Push):** Pass an immutable `record` (`update(WeatherEvent event)`). It preserves a fixed method signature while delivering a consistent point-in-time snapshot.

---

## Q2: Why avoid `ArrayList` in `Subject` implementations?
Iterating over a standard `ArrayList` using an enhanced `for` loop uses a fail-fast `Iterator`. If an observer calls `removeObserver(this)` inside its `update()` method, Java throws a `ConcurrentModificationException`. Using a standard index loop (`for (int i = 0; ...)`) skips the next element when items shift left.

---

## Q3: `CopyOnWriteArrayList` vs. `ConcurrentHashMap.newKeySet()`?
| Collection | Best Use Case | Trade-off |
| :--- | :--- | :--- |
| `CopyOnWriteArrayList` | Frequent notifications (`notify`), rare subscriptions (`add`/`remove`) | Copies the entire underlying array on every write ($O(N)$ write, fast cache-friendly read) |
| `ConcurrentHashMap.newKeySet()` | High-churn subscriptions (frequent `add`/`remove`) + multi-threading | $O(1)$ writes without full array copy, prevents duplicate registrations, no guaranteed order |

---

## Q4: How do we prevent the Lapsed Listener Problem (Memory Leaks)?
If a Subject holds strong references to Observers that are no longer needed, the Garbage Collector cannot reclaim them.
- **Fix:** Always explicitly call `removeObserver(observer)` during cleanup/lifecycle shutdown, or use `WeakReference` when observers have shorter lifecycles than the subject.

---

## Q5: Spring Boot Transaction Pitfall with Events
1. **Ghost Events:** A standard `@EventListener` fires immediately before the database commits. If a rollback occurs, listeners still execute. Use `@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)` instead.
2. **Database Writes Inside `AFTER_COMMIT`:** Because the outer transaction has already committed on the current thread, any repository `save()` inside an `AFTER_COMMIT` listener requires `@Transactional(propagation = Propagation.REQUIRES_NEW)` to open a fresh transaction and commit properly.