ALTER TABLE users ADD COLUMN external_id VARCHAR(255) UNIQUE;

ALTER TABLE reviews ADD CONSTRAINT uq_review_item_user UNIQUE (item_id, user_id);
