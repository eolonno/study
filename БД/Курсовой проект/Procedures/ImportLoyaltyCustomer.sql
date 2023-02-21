/* File format:
<?xml version="1.0" encoding="UTF-8"?>
<data>
  <row>
    <FIRSTNAME>XmlName1</FIRSTNAME>
    <LASTNAME>XmlLastName1</LASTNAME>
    <MOBILEPHONE>+4423498232349</MOBILEPHONE>
    <EMAIL>yahor.anikeyenka@email.com</EMAIL>
    <BIRTHDAY>2001-12-12</BIRTHDAY>
    <GENDER>Male</GENDER>
  </row>
  <row>
    <FIRSTNAME>XmlName2</FIRSTNAME>
    <LASTNAME>XmlLastName2</LASTNAME>
    <MOBILEPHONE>+44234982349</MOBILEPHONE>
    <EMAIL>yahor.anikeyenka@email.com</EMAIL>
    <BIRTHDAY>2001-12-12</BIRTHDAY>
    <GENDER>Male</GENDER>
  </row>
</data>
*/

CREATE OR REPLACE PROCEDURE ImportLoyaltyCustomer(FileName NVARCHAR2)
AS
    FileContent     XMLTYPE;
    FirstName       NVARCHAR2(128);
    LastName        NVARCHAR2(128);
    MobilePhone     NVARCHAR2(15);
    Email           NVARCHAR2(128);
    Birthday        DATE;
    Gender          NVARCHAR2(10);
    i               INT DEFAULT 1;
BEGIN
    FileContent := ReadFileForImport(FileName);
    LOOP
        BEGIN
            SELECT EXTRACTVALUE(FileContent, '/data/row['||i||']/FIRSTNAME') INTO FirstName FROM DUAL;
            SELECT EXTRACTVALUE(FileContent, '/data/row['||i||']/LASTNAME') INTO LastName FROM DUAL;
            SELECT EXTRACTVALUE(FileContent, '/data/row['||i||']/MOBILEPHONE') INTO MobilePhone FROM DUAL;
            SELECT EXTRACTVALUE(FileContent, '/data/row['||i||']/EMAIL') INTO Email FROM DUAL;
            SELECT TO_DATE(EXTRACTVALUE(FileContent, '/data/row['||i||']/BIRTHDAY'), 'yyyy-mm-dd') INTO Birthday FROM DUAL;
            SELECT EXTRACTVALUE(FileContent, '/data/row['||i||']/GENDER') INTO Gender FROM DUAL;

            IF FirstName IS NULL THEN EXIT; END IF;

            InsertLoyaltyCustomer(
                FIRSTNAME => FirstName,
                LASTNAME => LastName,
                MOBILEPHONE => MobilePhone,
                EMAIL => Email,
                BIRTHDAY => Birthday,
                GENDER => Gender);

            i := i + 1;
        END;
    END LOOP;
END;

CALL ImportLoyaltyCustomer('LoyaltyCustomer.xml');

SELECT *
FROM LoyaltyCustomer
WHERE FIRSTNAME = UTL_RAW.CAST_TO_RAW('C466C438D3A1BBEABCBCE29D665A2CC9'); -- Searching by name - FirstNameXml1

SELECT UTL_RAW.CAST_TO_RAW(DESENCRYPT('FirstNameXml1')) FROM DUAL;