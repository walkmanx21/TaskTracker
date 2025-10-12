--liquibase formatted sql

--changeset walkmanx21:1
CREATE TABLE IF NOT EXISTS Users (
    id INTEGER PRIMARY KEY GENERATED ALWAYS AS IDENTITY ,
    username VARCHAR(128) UNIQUE NOT NULL ,
    email VARCHAR(128) UNIQUE NOT NULL ,
    password VARCHAR NOT NULL
);