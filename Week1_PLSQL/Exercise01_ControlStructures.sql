-- =====================================================================
-- Exercise 1: Control Structures
-- =====================================================================

-- Scenario 1: Apply 1% loan-rate discount for customers > 60 years old
BEGIN
    FOR rec IN (
        SELECT c.CustomerID, c.DOB, l.LoanID, l.InterestRate
        FROM   Customers c
        JOIN   Loans     l ON c.CustomerID = l.CustomerID
    ) LOOP
        IF MONTHS_BETWEEN(SYSDATE, rec.DOB) / 12 > 60 THEN
            UPDATE Loans
               SET InterestRate = InterestRate - 1
             WHERE LoanID = rec.LoanID;
            DBMS_OUTPUT.PUT_LINE('Discount applied on LoanID=' || rec.LoanID);
        END IF;
    END LOOP;
    COMMIT;
END;
/

-- Scenario 2: Set IsVIP = 'Y' for customers with balance > 10,000
BEGIN
    FOR c IN (SELECT CustomerID, Balance FROM Customers) LOOP
        IF c.Balance > 10000 THEN
            UPDATE Customers SET IsVIP = 'Y' WHERE CustomerID = c.CustomerID;
            DBMS_OUTPUT.PUT_LINE('Promoted to VIP: CustomerID=' || c.CustomerID);
        END IF;
    END LOOP;
    COMMIT;
END;
/

-- Scenario 3: Print reminders for loans due in next 30 days
BEGIN
    FOR l IN (
        SELECT l.LoanID, l.CustomerID, l.EndDate, c.Name
        FROM Loans l JOIN Customers c ON l.CustomerID = c.CustomerID
        WHERE l.EndDate BETWEEN SYSDATE AND SYSDATE + 30
    ) LOOP
        DBMS_OUTPUT.PUT_LINE('REMINDER: ' || l.Name
                             || ' (CustID=' || l.CustomerID
                             || ') - loan ' || l.LoanID
                             || ' due on ' || TO_CHAR(l.EndDate, 'YYYY-MM-DD'));
    END LOOP;
END;
/
