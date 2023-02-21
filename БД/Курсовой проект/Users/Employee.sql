ALTER SESSION SET "_ORACLE_SCRIPT" = TRUE;

CREATE USER Employee IDENTIFIED BY Pa$$w0rd
    PROFILE EmployeeProfile
    ACCOUNT UNLOCK;

GRANT CREATE SESSION TO Employee;
GRANT EXECUTE ON TrafficCop TO Employee;
GRANT EXECUTE ON InsertLoyaltyCustomer TO Employee;

-- Employee Test

SELECT * FROM CinemaMerchant; -- Not available

-- Available
DECLARE RESPONSE CLOB;
BEGIN

    TrafficCop(XMLTYPE('
                <Request>
                    <RequestType>SELECT</RequestType>
                    <Select>SELECT * FROM CinemaMerchant</Select>
                </Request>'),
        RESPONSE);
    DBMS_OUTPUT.PUT_LINE(RESPONSE);
END;