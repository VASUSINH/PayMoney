ALTER TABLE transactions
    ADD COLUMN category VARCHAR(50) NOT NULL DEFAULT 'OTHER';

ALTER TABLE transactions
    ADD COLUMN description VARCHAR(500);