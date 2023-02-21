CREATE OR REPLACE FUNCTION ReadFileForImport(FileName NVARCHAR2)
RETURN XMLTYPE
AS
    FileContent CLOB;
    Buffer CLOB;
    FileDescriptor UTL_FILE.FILE_TYPE;
BEGIN
    FileDescriptor := UTL_FILE.FOPEN('EXPORTIMPORT', FileName, 'R');
    LOOP
        BEGIN
            UTL_FILE.GET_LINE(FileDescriptor, Buffer);
            FileContent := FileContent || Buffer;
            EXCEPTION WHEN NO_DATA_FOUND THEN EXIT;
        END;
    END LOOP;

    RETURN XMLTYPE(FileContent);
END;

SELECT ReadFileForImport('LoyaltyCustomer.xml') FROM DUAL;
