CREATE OR REPLACE PROCEDURE TrafficCop (XML XMLTYPE, Response OUT CLOB)
AS
    RequestType     NVARCHAR2(10);
    Query           CHAR(2048);
    TableName       NVARCHAR2(64);
    InsertFields    NVARCHAR2(1024);
    InsertValues    NVARCHAR2(1024);
    UpdateSet       NVARCHAR2(128);
    UpdateWhere     NVARCHAR2(256);
BEGIN

    SELECT UPPER(EXTRACTVALUE(XML, '/Request/RequestType')) INTO RequestType FROM DUAL;
    IF RequestType = 'SELECT' THEN
        SELECT EXTRACTVALUE(XML, '/Request/Select') INTO Query FROM DUAL;

        SELECT DBMS_XMLGEN.GETXML(Query) INTO Response FROM DUAL;

    ELSIF RequestType = 'INSERT' THEN
        SELECT UPPER(EXTRACTVALUE(XML, '/Request/Table')) INTO TableName FROM DUAL;
        SELECT UPPER(EXTRACTVALUE(XML, '/Request/Fields')) INTO InsertFields FROM DUAL;
        SELECT EXTRACTVALUE(XML, '/Request/Values') INTO InsertValues FROM DUAL;

        Query := 'INSERT INTO '||TableName||' ('||InsertFields||') VALUES ('||InsertValues||')';
        EXECUTE IMMEDIATE Query;
        Response := '<?xml version="1.0"?><Response>
                        <Message>OK</Message>
                    </Response>';

    ELSIF RequestType = 'UPDATE' THEN
        SELECT UPPER(EXTRACTVALUE(XML, '/Request/Table')) INTO TableName FROM DUAL;
        SELECT EXTRACTVALUE(XML, '/Request/Set') INTO UpdateSet FROM DUAL;
        SELECT EXTRACTVALUE(XML, '/Request/Where') INTO UpdateWhere FROM DUAL;

        Query := 'UPDATE '||TableName||' SET '||UpdateSet||' WHERE '||UpdateWhere;
        DBMS_OUTPUT.PUT_LINE(Query);
        EXECUTE IMMEDIATE Query;
        Response := '<?xml version="1.0"?><Response>
                        <Message>OK</Message>
                    </Response>';
    ELSE
        RAISE_APPLICATION_ERROR(-20001, 'Wrong request type or xml tree');
    END IF;
    COMMIT;
    EXCEPTION WHEN OTHERS THEN
        Response := '<?xml version="1.0"?><Response>
                        <Message>Error</Message>
                        <ErrorMessage>'||SQLERRM()||'</ErrorMessage>
                    </Response>';
        ROLLBACK;
END;