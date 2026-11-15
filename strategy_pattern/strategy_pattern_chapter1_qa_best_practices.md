# Strategy Pattern --- Chapter 1

ملخص مذاكرة ومراجعة Interview مبني على الجزء الذي درسناه من *Head First
Design Patterns*.

## 1. Summary

**Strategy Pattern** defines a family of algorithms, encapsulates each
one, and makes them interchangeable. It lets an algorithm vary
independently from the clients that use it.

في Duck Simulator فصلنا السلوكيات المتغيرة عن `Duck`: - `FlyBehavior`:
عقد سلوك الطيران. - `QuackBehavior`: عقد سلوك إصدار الصوت. - Concrete
classes مثل `FlyWithWings`, `FlyNoWay`, `FlyRocketPowered`, `Quack`,
`Squeak`, `MuteQuack` تقدم implementations مختلفة. - `Duck` تحتفظ بمراجع
للسلوكيات وتفوض التنفيذ إليها.

## 2. Class Structure

  -----------------------------------------------------------------------
  Type                                Responsibility
  ----------------------------------- -----------------------------------
  `Duck`                              Superclass مشتركة لأنواع البط

  `MallardDuck`, `RedheadDuck`,       أنواع Duck ترث من Duck
  `RubberDuck`, `DecoyDuck`           

  `FlyBehavior`                       Interface يحتوي `fly()`

  `FlyWithWings`, `FlyNoWay`,         Flying behavior implementations
  `FlyRocketPowered`                  

  `QuackBehavior`                     Interface يحتوي `quack()`

  `Quack`, `Squeak`, `MuteQuack`      Quacking behavior implementations
  -----------------------------------------------------------------------

### Delegation

``` java
public void performFly() {
    flyBehavior.fly();
}

public void performQuack() {
    quackBehavior.quack();
}
```

`Duck` لا تنفذ السلوك بنفسها؛ بل تفوضه إلى الـ behavior object.

### Runtime behavior change

``` java
public void setFlyBehavior(FlyBehavior fb) {
    flyBehavior = fb;
}

public void setQuackBehavior(QuackBehavior qb) {
    quackBehavior = qb;
}
```

``` java
Duck model = new ModelDuck();
model.performFly(); // I can't fly

model.setFlyBehavior(new FlyRocketPowered());
model.performFly(); // I'm flying with a rocket!
```

## 3. OOP Relationships

  Relationship   Meaning                   Java example
  -------------- ------------------------- ---------------------------------------
  IS-A           نوع من / وراثة            `MallardDuck extends Duck`
  HAS-A          يمتلك أو يحتوي على مرجع   `Duck` has a `FlyBehavior`
  IMPLEMENTS     ينفذ Interface            `FlyWithWings implements FlyBehavior`

**Composition:** بناء كائن باستخدام كائنات أخرى. في المثال، `Duck` تحتوي
على behavior objects وتحصل على السلوك من خلالها.

**Design principle: Favor composition over inheritance.**\
فضّل Composition على Inheritance عندما تمنحك مرونة أكبر في تركيب
السلوكيات وتغييرها. هذا لا يعني عدم استخدام الوراثة مطلقًا.

## 4. Core Design Principles

1.  **Identify the aspects of your application that vary and separate
    them from what stays the same.**\
    حدّد الأجزاء المتغيرة واعزلها عن الأجزاء الثابتة.
2.  **Program to an interface, not an implementation.**\
    اعتمد على supertype مثل Interface أو Abstract Class بدل Concrete
    Class. المقصود ليس ضرورة استخدام Java `interface` حرفيًا في كل حالة.
3.  **Favor composition over inheritance.**\
    استخدم تركيب الكائنات عندما يكون أنسب وأكثر مرونة من وراثة السلوك.

## 5. Interview Q&A

### Q1. What is the Strategy Pattern?

**Answer:** It defines a family of algorithms, encapsulates each one,
and makes them interchangeable. It lets an algorithm vary independently
from the clients that use it.

### Q2. What problem does Strategy solve in the Duck Simulator?

**Answer:** Inheritance made flying and quacking behavior difficult to
manage because not all ducks should fly or quack in the same way.
Strategy separates these behaviors into interchangeable objects.

### Q3. Why was inheritance not enough?

**Answer:** - Some ducks should not fly or quack. - Changes to shared
behavior can affect subclasses unexpectedly. - Overriding behavior in
many subclasses creates maintenance problems. - Different behavior
variants become difficult to manage.

### Q4. What does "encapsulate what varies" mean?

**Answer:** Identify the parts likely to change, separate them behind
abstractions, and keep stable parts independent of their
implementations.

### Q5. What does "program to an interface" mean?

**Answer:** Use a supertype as the declared type so different concrete
implementations can be assigned without making the client depend on a
specific implementation.

### Q6. Does "program to an interface" always require a Java interface?

**Answer:** No. Here, "interface" means a supertype. It can be a Java
interface or an abstract class.

### Q7. What is the difference between IS-A and HAS-A?

**Answer:** IS-A describes a type/inheritance relationship, such as
`MallardDuck` is a `Duck`. HAS-A describes an object holding or using
another object, such as a `Duck` having a `FlyBehavior`.

### Q8. What is composition?

**Answer:** Composition is a design technique in which an object is
built using other objects. In this example, a Duck contains behavior
objects and delegates behavior execution to them.

### Q9. What does "favor composition over inheritance" mean?

**Answer:** Prefer composing objects with the required behaviors when
that gives more flexibility than inheriting behavior from a superclass.
It does not mean inheritance should never be used.

### Q10. What is delegation?

**Answer:** Delegation means an object passes responsibility for an
operation to another object. `Duck.performFly()` delegates the actual
flying operation to `flyBehavior`.

### Q11. How can behavior change at runtime?

**Answer:** Store the behavior through an interface reference and
replace the implementation using a setter, such as
`setFlyBehavior(new FlyRocketPowered())`.

### Q12. What is a family of algorithms?

**Answer:** A group of interchangeable implementations that perform the
same general task in different ways. `FlyWithWings`, `FlyNoWay`, and
`FlyRocketPowered` form a family of flying behaviors.

### Q13. Why are behavior interfaces useful?

**Answer:** They define a common contract. Duck classes can use any
implementation of that contract without knowing its concrete class.

### Q14. Can a class use more than one strategy?

**Answer:** Yes. The Duck example uses two independent strategies: one
for flying and another for quacking.

### Q15. What is the benefit of changing a strategy without modifying the client?

**Answer:** The client remains independent of the concrete algorithm.
Another implementation can be selected without rewriting the code that
delegates to the strategy.

## 6. Best Practices

-   Identify what changes before designing the class structure.
-   Put each varying behavior behind its own abstraction.
-   Make clients depend on a supertype, not a concrete behavior class.
-   Use composition to give objects the behaviors they need.
-   Delegate behavior execution instead of embedding every
    implementation in the client.
-   Keep independent behaviors separate; changing flying should not
    require changing quacking.
-   Use interchangeable implementations to support runtime changes when
    needed.
-   Avoid forcing subclasses to inherit behavior that does not make
    sense for them.
-   "Favor composition over inheritance" does not mean "never use
    inheritance."
-   Aim for flexibility and easier maintenance, not merely fewer lines
    of code.

## 7. Quick Revision

  -----------------------------------------------------------------------
  Question                            Short answer
  ----------------------------------- -----------------------------------
  Strategy Pattern?                   Encapsulate a family of
                                      interchangeable algorithms.

  What varies in Duck?                Flying and quacking behaviors.

  IS-A?                               Inheritance/type relationship.

  HAS-A?                              Object contains or uses another
                                      object.

  IMPLEMENTS?                         A class fulfills an interface
                                      contract.

  Composition principle?              Favor composition over inheritance.

  Delegation?                         Hand behavior execution to a
                                      behavior object.

  Runtime change?                     Replace the strategy reference,
                                      e.g. through a setter.

  Program to an interface?            Depend on a supertype, not a
                                      concrete implementation.
  -----------------------------------------------------------------------

## 8. One-Minute Interview Answer

The Duck Simulator initially used inheritance to share flying and
quacking methods. This failed because not all ducks fly or quack in the
same way, and changes to shared behavior could affect subclasses
unexpectedly.

The Strategy Pattern solves this by extracting flying and quacking into
separate behavior interfaces with multiple implementations. Each Duck
contains references to behavior objects and delegates execution to them.
This uses composition, supports reuse, and allows behavior
implementations to be changed independently---even at runtime.

------------------------------------------------------------------------

**Study checkpoint:** You understand Strategy when you can explain why
inheritance caused problems, draw IS-A / HAS-A / IMPLEMENTS
relationships, and add a new behavior without modifying the existing
client code.
