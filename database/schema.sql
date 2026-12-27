CREATE DATABASE IF NOT EXISTS bankmanagementsystem;
USE bankmanagementsystem;

CREATE TABLE IF NOT EXISTS signup (
    formno VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100),
    fname VARCHAR(100),
    dob VARCHAR(20),
    gender VARCHAR(20),
    email VARCHAR(100),
    marital VARCHAR(20),
    address VARCHAR(200),
    city VARCHAR(50),
    state VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS signuptwo (
    formno VARCHAR(20) PRIMARY KEY,
    religion VARCHAR(50),
    education VARCHAR(50),
    category VARCHAR(50),
    income VARCHAR(50),
    occupation VARCHAR(50),
    pan VARCHAR(20),
    aadhar VARCHAR(20),
    citizen VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS signupThree (
    formno VARCHAR(20) PRIMARY KEY,
    accounttype VARCHAR(50),
    cardnumber VARCHAR(20),
    pinnumber VARCHAR(10),
    facility VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS login (
    formno VARCHAR(20) PRIMARY KEY,
    cardnumber VARCHAR(20),
    pin VARCHAR(10)
);

CREATE TABLE IF NOT EXISTS bank (
    pin VARCHAR(10),
    date VARCHAR(50),
    type VARCHAR(20),
    amount INT,
    INDEX idx_bank_pin (pin)
);
