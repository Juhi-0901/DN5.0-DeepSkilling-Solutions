-- =====================================================================
-- Exercise 2: Error Handling
-- =====================================================================

-- Scenario 1: SafeTransferFunds
CREATE OR REPLACE PROCEDURE SafeTransferFunds(
    p_from_account IN NUMBER,
    p_to_account   IN NUMBER,
    p_amount       IN NUMBER
) AS
    v_from_balance NUMBER;
    e_insufficient EXCEPTION;
BEGIN
    SELECT Balance INTO v_from_balance
      FROM Accounts WHERE AccountID = p_from_account
      FOR UPDATE;

    IF v_from_balance < p_amount THEN RAISE e_insufficient; END IF;

    UPDATE Accounts SET Balance = Balance - p_amount WHERE AccountID = p_from_account;
    UPDATE Accounts SET Balance = Balance + p_amount WHERE AccountID = p_to_account;
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Transferred ' || p_amount || ' from ' || p_from_account || ' to ' || p_to_account);

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        ROLLBACK;
        INSERT INTO ErrorLog(Description) VALUES ('Account not found in SafeTransferFunds');
        DBMS_OUTPUT.PUT_LINE('Account not found');
    WHEN e_insufficient THEN
        ROLLBACK;
        INSERT INTO ErrorLog(Description) VALUES ('Insufficient funds in ' || p_from_account);
        DBMS_OUTPUT.PUT_LINE('Insufficient funds');
    WHEN OTHERS THEN
        ROLLBACK;
        INSERT INTO ErrorLog(Description) VALUES ('Error: ' || SQLERRM);
        DBMS_OUTPUT.PUT_LINE('Unexpected error: ' || SQLERRM);
END SafeTransferFunds;
/

-- Scenario 2: UpdateSalary
CREATE OR REPLACE PROCEDURE UpdateSalary(
    p_employee_id IN NUMBER,
    p_percent     IN NUMBER
) AS
BEGIN
    UPDATE Employees
       SET Salary = Salary * (1 + p_percent / 100)
     WHERE EmployeeID = p_employee_id;

    IF SQL%ROWCOUNT = 0 THEN
        RAISE NO_DATA_FOUND;
    END IF;
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Salary updated for employee ' || p_employee_id);
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        INSERT INTO ErrorLog(Description) VALUES ('Employee ' || p_employee_id || ' not found');
        DBMS_OUTPUT.PUT_LINE('Employee not found');
    WHEN OTHERS THEN
        ROLLBACK;
        INSERT INTO ErrorLog(Description) VALUES ('UpdateSalary error: ' || SQLERRM);
END UpdateSalary;
/

-- Scenario 3: AddNewCustomer
CREATE OR REPLACE PROCEDURE AddNewCustomer(
    p_customer_id IN NUMBER,
    p_name        IN VARCHAR2,
    p_dob         IN DATE,
    p_balance     IN NUMBER
) AS
BEGIN
    INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
    VALUES (p_customer_id, p_name, p_dob, p_balance, SYSDATE);
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Customer added: ' || p_customer_id);
EXCEPTION
    WHEN DUP_VAL_ON_INDEX THEN
        INSERT INTO ErrorLog(Description) VALUES ('Duplicate CustomerID: ' || p_customer_id);
        DBMS_OUTPUT.PUT_LINE('Customer with same ID exists');
    WHEN OTHERS THEN
        ROLLBACK;
        INSERT INTO ErrorLog(Description) VALUES ('AddNewCustomer error: ' || SQLERRM);
END AddNewCustomer;
/
