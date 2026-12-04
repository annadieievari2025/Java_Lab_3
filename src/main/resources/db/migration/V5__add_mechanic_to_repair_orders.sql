ALTER TABLE repair_orders
    ADD COLUMN IF NOT EXISTS mechanic_id BIGINT;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'fk_repair_orders_mechanic'
    ) THEN
ALTER TABLE repair_orders
    ADD CONSTRAINT fk_repair_orders_mechanic
        FOREIGN KEY (mechanic_id)
            REFERENCES mechanics(id);
END IF;
END $$;