-- =====================================================================
-- Exercise 5: Triggers
-- =====================================================================

-- Scenario 1: Update LastModified on Customer update
CREATE OR REPLACE TRIGGER UpdateCustomerLastModified
BEFORE UPDATE ON Customers
FOR EACH ROW
BEGIN
    :NEW.LastModified := SYSDATE;
END;
/

-- Scenario 2: Log every transaction into AuditLog
CREATE OR REPLACE TRIGGER LogTransaction
AFTER INSERT ON Transactions
FOR EACH ROW
BEGIN
    INSERT INTO AuditLog(TransactionID, Description)
    VALUES (:NEW.TransactionID,
            'AccID=' || :NEW.AccountID || ' Amt=' || :NEW.Amount || ' Type=' || :NEW.TransactionType);
END;
/

-- Scenario 3: Enforce transaction business rules
CREATE OR REPLACE TRIGGER CheckTransactionRules
BEFORE INSERT ON Transactions
FOR EACH ROW
DECLARE
    v_balance NUMBER;
BEGIN
    SELECT Balance INTO v_balance FROM Accounts WHERE AccountID = :NEW.AccountID;

    IF :NEW.TransactionType = 'Withdrawal' AND :NEW.Amount > v_balance THEN
        RAISE_APPLICATION_ERROR(-20010, 'Withdrawal exceeds balance');
    END IF;

    IF :NEW.TransactionType = 'Deposit' AND :NEW.Amount <= 0 THEN
        RAISE_APPLICATION_ERROR(-20011, 'Deposit must be positive');
    END IF;
END;
/
