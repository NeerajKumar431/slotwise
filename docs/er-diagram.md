# SlotWise: ER Diagram

```mermaid
erDiagram
    USERS ||--o| PROVIDER_PROFILES : "has (if provider)"
    PROVIDER_PROFILES ||--o{ SERVICE_OFFERINGS : offers
    PROVIDER_PROFILES ||--o{ AVAILABILITY_SLOTS : defines
    USERS ||--o{ BOOKINGS : makes
    SERVICE_OFFERINGS ||--o{ BOOKINGS : "booked in"

    USERS {
        bigint id PK
        varchar full_name
        varchar email UK
        varchar password
        varchar role "CUSTOMER, PROVIDER, ADMIN"
        timestamp created_at
    }

    PROVIDER_PROFILES {
        bigint id PK
        bigint user_id FK, UK
        varchar business_name
        text description
        varchar category
        varchar phone
    }

    SERVICE_OFFERINGS {
        bigint id PK
        bigint provider_id FK
        varchar name
        text description
        int duration_minutes
        decimal price
        boolean active
    }

    AVAILABILITY_SLOTS {
        bigint id PK
        bigint provider_id FK
        varchar day_of_week "MONDAY to SUNDAY"
        time start_time
        time end_time
    }

    BOOKINGS {
        bigint id PK
        bigint customer_id FK
        bigint service_id FK
        timestamp start_time
        timestamp end_time
        varchar status "PENDING, CONFIRMED, REJECTED, CANCELLED"
        timestamp created_at
        bigint version "optimistic locking"
    }
```