-- SQL: Create "customer" table based on CustomerEntity (extends Person)
-- Java source:
--  - CustomerEntity (id: UUID, password: String, status: boolean)
--  - Person (firstName, lastName, identification, gender, phone, address)
-- Notes:
--  - Java camelCase fields are mapped to snake_case SQL column names.
--  - Gender is constrained to values from the Java enum (M, F).
--  - All fields annotated with @NonNull are marked NOT NULL in SQL.

CREATE TABLE IF NOT EXISTS customer (
    id UUID PRIMARY KEY,
    first_name VARCHAR(200) NOT NULL,
    last_name VARCHAR(200) NOT NULL,
    identification VARCHAR(100) NOT NULL,
    gender CHAR(1) NOT NULL CHECK (gender IN ('M', 'F')),
    phone VARCHAR(50) NOT NULL,
    address TEXT NOT NULL,
    password TEXT NOT NULL,
    status BOOLEAN NOT NULL DEFAULT TRUE
);

-- Create a unique index for identification (idempotent)
CREATE UNIQUE INDEX IF NOT EXISTS idx_customer_identification ON customer (identification);
