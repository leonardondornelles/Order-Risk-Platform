CREATE TABLE orders (
                        id       UUID PRIMARY KEY,
                        symbol   VARCHAR(255)   NOT NULL,
                        side     VARCHAR(255)   NOT NULL CHECK (side IN ('BUY', 'SELL')),
                        quantity INTEGER        NOT NULL,
                        price    NUMERIC(19, 4) NOT NULL
);