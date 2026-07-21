CREATE DATABASE financeApp;

USE financeApp;

CREATE TABLE accountTypes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    typeAccount VARCHAR(255) NOT NULL
);

CREATE TABLE appUser (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    passwordHash VARCHAR(255) NOT NULL,
    createdAt DATE NOT NULL
);

CREATE TABLE transactionTypes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    typeTransaction VARCHAR(255) NOT NULL
);

CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    typeCategory VARCHAR(255) NOT NULL,
    createdAt DATE DEFAULT CURRENT_TIMESTAMP,
    updatedAt DATETIME DEFAULT CURRENT_TIMESTAMP
    ON UPDATE CURRENT_TIMESTAMP,
    userID INT NOT NULL,

    FOREIGN KEY (userID) REFERENCES appUser(id)
);




CREATE TABLE accounts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    userID INT NOT NULL,
    descriptionAccount TEXT, 
    typeAccountID INT NOT NULL,
    balance DECIMAL(10,2) DEFAULT 0,

    FOREIGN KEY (userID) REFERENCES appUser(id),
    FOREIGN KEY (typeAccountID) REFERENCES accountTypes(id)

);

CREATE TABLE budgets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    createdAt DATE NOT NULL,
    updatedAt DATE,
    userID INT NOT NULL,
    maxValue DECIMAL(10,2),
    startDate DATE,
    endDate DATE,
    isRecurrent BOOLEAN NOT NULL,
    categoryID INT NOT NULL,


    FOREIGN KEY (userID) REFERENCES appUser(id),
    FOREIGN KEY (categoryID) REFERENCES categories(id)
);

CREATE TABLE recurringUnits (
    id INT AUTO_INCREMENT PRIMARY KEY,
    typeRecurringUnit VARCHAR(255) NOT NULL

);

CREATE TABLE recurringTransactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    valueTransaction DECIMAL(10,2) NOT NULL,
    transactionType INT NOT NULL,
    categoryID INT NOT NULL,
    descriptionRecurringTransaction TEXT,
    userID INT NOT NULL,
    recurringUnit INT NOT NULL,
    accountID INT NOT NULL,



    FOREIGN KEY (transactionType) REFERENCES transactionTypes(id),
    FOREIGN KEY (categoryID) REFERENCES categories(id),
    FOREIGN KEY (userID) REFERENCES appUser(id),
    FOREIGN KEY (accountID) REFERENCES accounts(id),
    FOREIGN KEY (recurringUnit) REFERENCES recurringUnits(id)
);

CREATE TABLE transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    valueTransaction DECIMAL(10,2) NOT NULL,
    transactionType INT NOT NULL,
    createdAt DATE NOT NULL,
    updatedAt DATE,
    categoryID INT NOT NULL,
    title VARCHAR(255) NOT NULL,
    userID INT NOT NULL,
    targetAccountID INT NULL,
    originAccountID INT NULL,
    transactionDescription TEXT,


    FOREIGN KEY (transactionType) REFERENCES transactionTypes(id),
    FOREIGN KEY (categoryID) REFERENCES categories(id),
    FOREIGN KEY (userID) REFERENCES appUser(id),
    FOREIGN KEY (targetAccountID) REFERENCES accounts(id),
    FOREIGN KEY (originAccountID) REFERENCES accounts(id)
);