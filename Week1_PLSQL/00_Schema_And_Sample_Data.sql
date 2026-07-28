-- =====================================================================
-- Schema for PL/SQL exercises (Oracle DB)
-- =====================================================================

CREATE TABLE Customers (
    CustomerID   NUMBER PRIMARY KEY,
    Name         VARCHAR2(100),
    DOB          DATE,
    Balance      NUMBER,
    IsVIP        CHAR(1) DEFAULT 'N',
    LastModified DATE
);

CREATE TABLE Accounts (
    AccountID    NUMBER PRIMARY KEY,
    CustomerID   NUMBER,
    AccountType  VARCHAR2(20),
    Balance      NUMBER,
    LastModified DATE,
    FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)
);

CREATE TABLE Transactions (
    TransactionID   NUMBER PRIMARY KEY,
    AccountID       NUMBER,
    TransactionDate DATE,
    Amount          NUMBER,
    TransactionType VARCHAR2(10),
    FOREIGN KEY (AccountID) REFERENCES Accounts(AccountID)
);

CREATE TABLE Loans (
    LoanID       NUMBER PRIMARY KEY,
    CustomerID   NUMBER,
    LoanAmount   NUMBER,
    InterestRate NUMBER,
    StartDate    DATE,
    EndDate      DATE,
    FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)
);

CREATE TABLE Employees (
    EmployeeID NUMBER PRIMARY KEY,
    Name       VARCHAR2(100),
    Position   VARCHAR2(50),
    Salary     NUMBER,
    Department VARCHAR2(50),
    HireDate   DATE
);

CREATE TABLE AuditLog (
    LogID           NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    TransactionID   NUMBER,
    Description     VARCHAR2(4000),
    LogDate         DATE DEFAULT SYSDATE
);

CREATE TABLE ErrorLog (
    LogID       NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    Description VARCHAR2(4000),
    LogDate     DATE DEFAULT SYSDATE
);

-- ==== Sample data ====
INSERT INTO Customers VALUES (1, 'John Doe',    TO_DATE('1985-05-15','YYYY-MM-DD'), 1000,  'N', SYSDATE);
INSERT INTO Customers VALUES (2, 'Jane Smith',  TO_DATE('1990-07-20','YYYY-MM-DD'), 1500,  'N', SYSDATE);
INSERT INTO Customers VALUES (3, 'Old Timer',   TO_DATE('1958-01-10','YYYY-MM-DD'), 15000, 'N', SYSDATE);

INSERT INTO Accounts VALUES (1, 1, 'Savings',  1000, SYSDATE);
INSERT INTO Accounts VALUES (2, 2, 'Checking', 1500, SYSDATE);
INSERT INTO Accounts VALUES (3, 3, 'Savings',  15000,SYSDATE);

INSERT INTO Transactions VALUES (1, 1, SYSDATE, 200, 'Deposit');
INSERT INTO Transactions VALUES (2, 2, SYSDATE, 300, 'Withdrawal');

INSERT INTO Loans VALUES (1, 1, 5000, 5,  SYSDATE, ADD_MONTHS(SYSDATE, 60));
INSERT INTO Loans VALUES (2, 3, 8000, 6,  SYSDATE, ADD_MONTHS(SYSDATE, 12));

INSERT INTO Employees VALUES (1, 'Alice Johnson', 'Manager',  70000, 'HR', TO_DATE('2015-06-15','YYYY-MM-DD'));
INSERT INTO Employees VALUES (2, 'Bob Brown',     'Developer',60000, 'IT', TO_DATE('2017-03-20','YYYY-MM-DD'));
COMMIT;
