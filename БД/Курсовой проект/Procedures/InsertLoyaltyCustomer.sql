CREATE OR REPLACE PROCEDURE InsertLoyaltyCustomer(
    FirstName NVARCHAR2,
    LastName NVARCHAR2,
    MobilePhone NVARCHAR2,
    Email NVARCHAR2,
    Birthday DATE,
    Gender NVARCHAR2)
IS
BEGIN
    INSERT INTO LOYALTYCUSTOMER VALUES (
        SYS_GUID(),
        UTL_RAW.CAST_TO_RAW(DESEncrypt(FirstName)),
        UTL_RAW.CAST_TO_RAW(DESEncrypt(LastName)),
        UTL_RAW.CAST_TO_RAW(DESEncrypt(MobilePhone)),
        UTL_RAW.CAST_TO_RAW(DESEncrypt(Email)),
        UTL_RAW.CAST_TO_RAW(DESEncrypt(TO_CHAR(Birthday,'YYYY-MM-DD'))),
        UTL_RAW.CAST_TO_RAW(DESEncrypt(Gender))
        );
    COMMIT;
    EXCEPTION WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE(SQLERRM);
END;

SELECT * FROM LOYALTYCUSTOMER;
CALL InsertLoyaltyCustomer('Yahor', 'Anikeyenka', '2342834423', 'email.com', TO_DATE('20020315', 'yyyymmdd'), 'm');
