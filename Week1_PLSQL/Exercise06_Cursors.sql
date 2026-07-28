-- =====================================================================
-- Exercise 6: Cursors
-- =====================================================================

-- Scenario 1: Generate monthly statements
CREATE OR REPLACE PROCEDURE GenerateMonthlyStatements AS
    CURSOR c_tx IS
        SELECT c.Name, t.TransactionID, t.TransactionDate, t.Amount, t.TransactionType
          FROM Transactions t
          JOIN Accounts     a ON t.AccountID  = a.AccountID
          JOIN Customers    c ON a.CustomerID = c.CustomerID
         WHERE EXTRACT(MONTH FROM t.TransactionDate) = EXTRACT(MONTH FROM SYSDATE)
           AND EXTRACT(YEAR  FROM t.TransactionDate) = EXTRACT(YEAR  FROM SYSDATE)
         ORDER BY c.Name, t.TransactionDate;
BEGIN
    FOR r IN c_tx LOOP
        DBMS_OUTPUT.PUT_LINE(RPAD(r.Name, 20) || ' ' ||
                             TO_CHAR(r.TransactionDate, 'YYYY-MM-DD') || ' ' ||
                             RPAD(r.TransactionType, 12) || ' ' || r.Amount);
    END LOOP;
END GenerateMonthlyStatements;
/

-- Scenario 2: Apply annual maintenance fee
CREATE OR REPLACE PROCEDURE ApplyAnnualFee(p_fee IN NUMBER) AS
    CURSOR c_accts IS SELECT AccountID FROM Accounts FOR UPDATE;
    v_id Accounts.AccountID%TYPE;
BEGIN
    OPEN c_accts;
    LOOP
        FETCH c_accts INTO v_id;
        EXIT WHEN c_accts%NOTFOUND;
        UPDATE Accounts
           SET Balance = Balance - p_fee,
               LastModified = SYSDATE
         WHERE CURRENT OF c_accts;
    END LOOP;
    CLOSE c_accts;
    COMMIT;
END ApplyAnnualFee;
/

-- Scenario 3: Update loan interest rates
CREATE OR REPLACE PROCEDURE UpdateLoanInterestRates(p_delta_pct IN NUMBER) AS
    CURSOR c_loans IS SELECT LoanID, InterestRate FROM Loans FOR UPDATE;
BEGIN
    FOR r IN c_loans LOOP
        UPDATE Loans SET InterestRate = InterestRate + p_delta_pct WHERE CURRENT OF c_loans;
        DBMS_OUTPUT.PUT_LINE('LoanID=' || r.LoanID || ' new rate=' || (r.InterestRate + p_delta_pct));
    END LOOP;
    COMMIT;
END UpdateLoanInterestRates;
/
