CREATE DATABASE IF NOT EXISTS medicare_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE medicare_db;
-- Spring Boot / Hibernate creates and updates the entity tables on first run.
-- For development only. Do not use ddl-auto=update as a production migration strategy.
