-- =====================================================================
-- Exercise 4: Functions
-- =====================================================================

-- Scenario 1: CalculateAge
CREATE OR REPLACE FUNCTION CalculateAge(p_dob IN DATE) RETURN NUMBER IS
BEGIN
    RETURN FLOOR(MONTHS_BETWEEN(SYSDATE, p_dob) / 12);
END CalculateAge;
/

-- Scenario 2: CalculateMonthlyInstallment
CREATE OR REPLACE FUNCTION CalculateMonthlyInstallment(
    p_amount    IN NUMBER,
    p_rate_pct  IN NUMBER,
    p_years     IN NUMBER
) RETURN NUMBER IS
    v_monthly_rate NUMBER;
    v_n            NUMBER;
    v_emi          NUMBER;
BEGIN
    v_monthly_rate := (p_rate_pct / 100) / 12;
    v_n            := p_years * 12;
    IF v_monthly_rate = 0 THEN
        RETURN p_amount / v_n;
    END IF;
    v_emi := (p_amount * v_monthly_rate * POWER(1 + v_monthly_rate, v_n))
             / (POWER(1 + v_monthly_rate, v_n) - 1);
    RETURN ROUND(v_emi, 2);
END CalculateMonthlyInstallment;
/

-- Scenario 3: HasSufficientBalance
CREATE OR REPLACE FUNCTION HasSufficientBalance(
    p_account_id IN NUMBER,
    p_amount     IN NUMBER
) RETURN BOOLEAN IS
    v_balance NUMBER;
BEGIN
    SELECT Balance INTO v_balance FROM Accounts WHERE AccountID = p_account_id;
    RETURN v_balance >= p_amount;
EXCEPTION
    WHEN NO_DATA_FOUND THEN RETURN FALSE;
END HasSufficientBalance;
/

-- Test
SET SERVEROUTPUT ON;
DECLARE
    v_age NUMBER;
    v_emi NUMBER;
BEGIN
    v_age := CalculateAge(TO_DATE('1985-05-15','YYYY-MM-DD'));
    DBMS_OUTPUT.PUT_LINE('Age: ' || v_age);
    v_emi := CalculateMonthlyInstallment(1000000, 8.5, 20);
    DBMS_OUTPUT.PUT_LINE('EMI on 10L, 8.5%, 20yr: ' || v_emi);
END;
/
