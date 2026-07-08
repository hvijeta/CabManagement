# Master Creational Design Patterns in Java

Five patterns. One sentence each. Run the demos. Never forget again.

## Quick cheat sheet (print this)

| Pattern | One-liner | When to use | Memory hook |
|---------|-----------|-------------|-------------|
| **Singleton** | Exactly one instance | Shared config, logger, pool | One TV remote |
| **Factory Method** | Subclass chooses the product | Same workflow, different products | Pizza shops |
| **Abstract Factory** | Factory creates a matching set | Related products must match | IKEA furniture set |
| **Builder** | Step-by-step construction | Many optional fields | Subway sandwich |
| **Prototype** | Clone an existing object | Copy is cheaper than rebuild | Ctrl+C, Ctrl+V |

## The one diagram to remember

```
                    WHO creates the object?
                              |
        +---------------------+---------------------+
        |                     |                     |
   "Just one"           "A factory"           "Step by step"
        |                     |                     |
    SINGLETON          FACTORY METHOD            BUILDER
                            |
                    "A whole matching set"
                            |
                   ABSTRACT FACTORY

   "Copy what exists"  →  PROTOTYPE  (sits beside the others)
```

## Run the examples

```bash
cd creational-patterns
mkdir -p out
find src/main/java -name "*.java" | xargs javac -d out
java -cp out patterns.Main
```

---

## 1. Singleton — "Only one boss"

**Problem:** Multiple `new AppConfig()` objects waste memory and disagree on settings.

**Solution:** Hide `new`, expose `getInstance()`.

```java
AppConfig a = AppConfig.getInstance();
AppConfig b = AppConfig.getInstance();
// a == b  →  true (same object)
```

**Rules:**
- Private constructor
- Static instance field
- Public static getter

**Real world:** `Runtime.getRuntime()`, Spring `@Singleton` beans, DB connection pools.

**Don't confuse with:** A static utility class (no instance at all).

---

## 2. Factory Method — "Subclasses pick the product"

**Problem:** Client code shouldn't be littered with `new EmailNotification()` vs `new SmsNotification()`.

**Solution:** Parent defines `createNotification()`; each child returns its own type.

```java
NotificationService service = new EmailService();
service.notifyUser("Hello");  // uses EmailNotification internally
```

**Key idea:** The *creation* is delegated to subclasses. The *workflow* (`notifyUser`) stays in the parent.

**Real world:** `Calendar.getInstance()`, `Collection.iterator()` implementations.

**Don't confuse with:** Simple static factory (`NotificationFactory.create("email")`) — that's a helper, not the GoF Factory Method pattern.

---

## 3. Abstract Factory — "Matching furniture set"

**Problem:** You need `Button` + `Checkbox` that look consistent (all Windows or all Mac).

**Solution:** One `UIFactory` creates the whole family.

```java
UIFactory factory = new MacFactory();
Button btn = factory.createButton();       // Mac style
Checkbox box = factory.createCheckbox();   // Mac style — matches!
```

**Factory Method vs Abstract Factory:**

| | Factory Method | Abstract Factory |
|--|----------------|------------------|
| Creates | **One** product type | **Multiple related** products |
| Via | One method in subclass | Whole factory interface |
| Example | `createNotification()` | `createButton()` + `createCheckbox()` |

**Real world:** JDBC (`Connection`, `Statement`, `ResultSet` from same driver), cross-platform UI kits.

---

## 4. Builder — "Subway sandwich"

**Problem:** `new Burger(bun, patty, cheese, lettuce, tomato, ...)` — 32 constructor combinations!

**Solution:** Fluent builder with defaults.

```java
Burger burger = Burger.builder()
    .bun("brioche")
    .cheese(true)
    .build();
```

**Rules:**
- Private constructor on product (only Builder can call it)
- Builder methods return `this` for chaining
- `build()` returns the final immutable object

**Real world:** `StringBuilder`, Lombok `@Builder`, `HttpRequest.newBuilder()`.

**Don't confuse with:** Abstract Factory (creates families) or Factory Method (subclass override).

---

## 5. Prototype — "Ctrl+C, Ctrl+V"

**Problem:** Building a complex `Document` from scratch is slow; you already have a good template.

**Solution:** Clone it, then tweak the copy.

```java
Document copy = template.clone();
copy.setTitle("Invoice #42");  // template unchanged
```

**Rules:**
- Implement `Cloneable`
- Override `clone()` (or use copy constructor / serialization)
- Watch out for **deep vs shallow copy** when fields are mutable objects (lists, maps)

**Real world:** `Object.clone()`, game entity spawning, config templates.

---

## How to pick the right pattern (decision tree)

```
Do you need exactly ONE instance?
  YES → Singleton

Do you need to COPY an existing object?
  YES → Prototype

Does the object have MANY optional parts?
  YES → Builder

Do you need a SET of related products (Button + Checkbox)?
  YES → Abstract Factory

Do subclasses need to choose ONE product type?
  YES → Factory Method
```

---

## Study plan (so you never forget)

1. **Day 1:** Run `patterns.Main`, read output alongside this README.
2. **Day 2:** Close the README. Draw the cheat-sheet table from memory.
3. **Day 3:** Implement ONE pattern from scratch (pick Builder — easiest).
4. **Day 4:** Explain Factory Method vs Abstract Factory out loud to yourself.
5. **Day 5:** Quiz — given a scenario, name the pattern (see below).

### Practice scenarios

| Scenario | Pattern |
|----------|---------|
| App-wide theme settings | Singleton |
| `Logger.getInstance()` | Singleton |
| Payment: credit card OR PayPal, same checkout flow | Factory Method |
| Windows/Mac/Linux UI components that must match | Abstract Factory |
| HTTP request with 20 optional headers | Builder |
| Duplicate a game enemy from a template | Prototype |
| Clone a spreadsheet with formulas | Prototype |

---

## Project layout

```
creational-patterns/
├── README.md                          ← you are here
└── src/main/java/patterns/
    ├── Main.java                      ← run all demos
    ├── singleton/AppConfig.java
    ├── factorymethod/                 ← Notification + services
    ├── abstractfactory/               ← UI kit (Windows vs Mac)
    ├── builder/Burger.java
    └── prototype/Document.java
```

Happy learning. Run the code, say the memory hooks out loud, and you'll own these patterns.
