SELECT * FROM CinemaMerchant;

-- SELECT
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

-- INSERT
DECLARE Response CLOB;
BEGIN

    TrafficCop(XMLTYPE('
                <Request>
                    <RequestType>INSERT</RequestType>
                    <Table>CinemaMerchant</Table>
                    <Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields>
                    <Values>SYS_GUID(), ''Merchant 4'', ''4 Street'', ''1234331235'', ''mail4.ru'', 1</Values>
                </Request>'),
        Response);
    DBMS_OUTPUT.PUT_LINE(Response);
END;

-- UPDATE
DECLARE Response CLOB;
BEGIN
    TrafficCop(XMLTYPE('
                <Request>
                    <RequestType>UPDATE</RequestType>
                    <Table>CinemaMerchant</Table>
                    <Set>MerchantEmail = ''email.com''</Set>
                    <Where>MerchantEmail = ''mail.ru''</Where>
                </Request>'),
        Response);
    DBMS_OUTPUT.PUT_LINE(Response);
END;

-- Check exception handle
DECLARE Response CLOB;
BEGIN
    TrafficCop(XMLTYPE('
                <Request>
                    <RequestType>UPDATEE</RequestType>
                    <Table>CinemaMerchant</Table>
                    <Set>MerchantEmail = ''email.com''</Set>
                    <Where>MerchantEmail = ''mail.ru''</Where>
                </Request>'),
        Response);
    DBMS_OUTPUT.PUT_LINE(Response);
END;

DECLARE Response CLOB;
BEGIN
    TrafficCop(XMLTYPE('
                <Request>
                    <RequestType>UPDATE</RequestType>
                    <Table>CinemaM</Table>
                    <Set>MerchantEmail = ''email.com''</Set>
                    <Where>MerchantEmail = ''mail.ru''</Where>
                </Request>'),
        Response);
    DBMS_OUTPUT.PUT_LINE(Response);
END;

DECLARE Response CLOB;
BEGIN
    TrafficCop(XMLTYPE('
                <Req>
                    <RequestType>UPDATE</RequestType>
                    <Table>Cinema</Table>
                    <Set>MerchantEmail = ''email.com''</Set>
                    <Where>MerchantEmail = ''mail.ru''</Where>
                </Req>'),
        Response);
    DBMS_OUTPUT.PUT_LINE(Response);
END;
