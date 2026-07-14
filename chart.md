# PancakeLab — Domain & Flow Diagrams

This document describes how the **domains** and **users (roles)** of PancakeLab interact,
enriched with the main application flows. All diagrams use [Mermaid](https://mermaid.js.org/).

---

## 1. Domain Class Diagram

Shows the domain entities, their key attributes, and relationships.

```mermaid
classDiagram
    direction LR

    class User {
        +Long id
        +String name
        +String username
        +String password
        +Role role
        +boolean active
    }

    class Role {
        <<enumeration>>
        ADMIN
        DISCIPLE
        CHEF
        COURIER
    }

    class Order {
        +Long id
        +Status status
        +LocalDateTime createdTimestamp
        +LocalDateTime updatedTimestamp
    }

    class Detail {
        +Integer quantity
    }

    class Status {
        <<enumeration>>
        DRAFT
        CONFIRMED
        COOKING
        READY
        DELIVERING
        COMPLETED
    }

    class Address {
        +Long id
        +String name
        +Integer building
        +Integer room
    }

    class Pancake {
        +Long id
        +String name
        +Map~Ingredient,Integer~ ingredients
        +getDescription()
    }

    class Ingredient {
        <<enumeration>>
        MILK_CHOCOLATE
        DARK_CHOCOLATE
        WHIPPED_CREAM
        HAZELNUTS
    }

    class Menu {
        +Long id
        +String name
    }

    class Delivery {
        +Long id
        +LocalDateTime createdTimestamp
        +LocalDateTime updatedTimestamp
    }

    User "1" --> "1" Role : has
    Order "1" --> "1" User : placed by (DISCIPLE)
    Order "1" --> "1" Address : delivered to
    Order "1" --> "*" Detail : contains
    Order "1" --> "1" Status : has
    Detail "1" --> "1" Pancake : of
    Pancake "*" --> "*" Ingredient : made of
    Menu "1" --> "*" Pancake : offers
    Menu "1" --> "*" Ingredient : offers
    Delivery "1" --> "1" Order : ships
    Delivery "1" --> "1" User : assigned to (COURIER)
```

---

## 2. Actors (Roles) & Their Interactions

Which role touches which part of the system.

```mermaid
flowchart TB
    subgraph Actors
        Disciple([DISCIPLE / Customer])
        Chef([CHEF])
        Courier([COURIER])
        Admin([ADMIN])
    end

    subgraph Domains
        Menu[[Menu]]
        Order[[Order]]
        Pancake[[Pancake]]
        Delivery[[Delivery]]
        UserD[[User]]
    end

    Disciple -->|browse| Menu
    Disciple -->|create / addPancake / addIngredient| Order
    Disciple -->|confirm / cancel / getStatus| Order
    Order --> Pancake

    Chef -->|nextOrder / startCooking / completeCooking| Order
    Courier -->|nextDelivery / startDelivery / completeDelivery| Delivery
    Delivery --> Order

    Admin -->|manage| UserD
    Disciple -. signs in .-> UserD
    Chef -. signs in .-> UserD
    Courier -. signs in .-> UserD
```

---

## 3. Order Status State Machine

The status of an `Order` can only advance **one step forward** in enum order
(validated in `OrderServiceImpl.changeStatus`). `Cancel` removes a `DRAFT` order.

```mermaid
stateDiagram-v2
    [*] --> DRAFT : create (DISCIPLE)
    DRAFT --> CONFIRMED : confirm (DISCIPLE)
    CONFIRMED --> COOKING : startCooking (CHEF)
    COOKING --> READY : completeCooking (CHEF)
    READY --> DELIVERING : startDelivery (COURIER)
    DELIVERING --> COMPLETED : completeDelivery (COURIER)
    COMPLETED --> [*]

    DRAFT --> [*] : cancel (DISCIPLE)

    note right of DRAFT
        addPancake / addIngredient
        allowed while DRAFT
    end note
```

---

## 4. End-to-End Order Lifecycle (Sequence)

How a customer's order flows across roles and layers
(Controller → Service → DAO), from ordering to delivery.

```mermaid
sequenceDiagram
    actor Disciple
    actor Chef
    actor Courier
    participant OC as OrderController
    participant CC as ChefController
    participant DC as DeliveryController
    participant OS as OrderService
    participant DAO as OrderDAO

    Note over Disciple,DAO: Ordering (DISCIPLE)
    Disciple->>OC: menu()
    OC->>OS: getMenu()
    OS-->>OC: Menu
    OC-->>Disciple: MenuDTO

    Disciple->>OC: create(user, address)
    OC->>OS: create(userId, address)
    OS->>DAO: save(order[DRAFT])
    OS-->>OC: Order
    OC-->>Disciple: OrderDTO

    Disciple->>OC: addPancake(order, pancake, qty)
    OC->>OS: addPancake(...)
    OS->>DAO: save(order)

    Disciple->>OC: confirm(order)
    OC->>OS: confirm(order)
    Note right of OS: validate DRAFT → CONFIRMED
    OS->>DAO: save(order[CONFIRMED])

    Note over Chef,DAO: Cooking (CHEF)
    Chef->>CC: nextOrder()
    CC->>OS: nextOrder(CONFIRMED)
    OS->>DAO: findFirstByStatus(CONFIRMED)
    OS-->>CC: Order
    CC-->>Chef: CookOrderDTO

    Chef->>CC: start(cookOrder)
    CC->>OS: startCooking(order)
    Note right of OS: validate CONFIRMED → COOKING
    OS->>DAO: save(order[COOKING])

    Chef->>CC: complete(cookOrder)
    CC->>OS: completeCooking(order)
    Note right of OS: validate COOKING → READY
    OS->>DAO: save(order[READY])

    Note over Courier,DAO: Delivery (COURIER)
    Courier->>DC: nextDelivery(courier)
    DC->>OS: nextOrder(READY)
    OS-->>DC: Order
    DC-->>Courier: DeliveryDTO

    Courier->>DC: start(delivery)
    DC->>OS: startDelivery(order)
    Note right of OS: validate READY → DELIVERING
    OS->>DAO: save(order[DELIVERING])

    Courier->>DC: complete(delivery)
    DC->>OS: completeDelivery(order)
    Note right of OS: validate DELIVERING → COMPLETED
    OS->>DAO: save(order[COMPLETED])
    DC-->>Courier: DeliveryDTO
```

---

## 5. Layered Architecture Overview

Each request passes through the same layered pipeline.

```mermaid
flowchart LR
    Client([Client / Role])
    subgraph API["API Layer (DTOs)"]
        Ctrl[Controllers<br/>User / Order / Chef / Delivery]
    end
    subgraph Domain["Domain Layer"]
        Svc[Services<br/>User / Order / Address]
        Conv[Converters<br/>DTO ⇄ Domain]
    end
    subgraph Persistence["Persistence Layer"]
        Dao[DAOs<br/>in-memory + ReentrantLock]
    end

    Client -->|DTO| Ctrl
    Ctrl --> Conv
    Ctrl --> Svc
    Svc --> Dao
    Svc --> Conv
    Dao -->|Domain| Svc
    Ctrl -->|ApiResponse&lt;DTO&gt;| Client
```

---

### Notes
- **Roles**: `DISCIPLE` (customer) places/confirms orders, `CHEF` cooks, `COURIER` delivers, `ADMIN` manages users.
- **Status guard**: transitions are strictly sequential — e.g. a `DELIVERING` order can never revert to `CONFIRMED`.
- **Address reuse**: `AddressService.getOrCreate` reuses an existing building/room address or creates a new one.
- **Composition root**: `CafeFacade` wires all DAOs, converters, services, and controllers.

