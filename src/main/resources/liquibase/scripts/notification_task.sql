-- liquibase formatted sql

-- changeset a.davydov:1
CREATE TABLE notification_task (
id BIGSERIAL PRIMARY KEY,
chat_id BIGINT,
message TEXT,
local_date TIMESTAMP);
