CREATE OR REPLACE PROCEDURE IssueTicket(
    TicketIdValue RAW,
    TerminalIdValue RAW,
    LoyaltyCardIdValue RAW DEFAULT NULL
)
AS
    LoyaltyCardStatusValue          NVARCHAR2(128) DEFAULT NULL;
    LoyaltyCardExpirationDate       DATE DEFAULT NULL;
    LoyaltyCardBonusesPercents      INT DEFAULT NULL;
    TicketPriceValue                DECIMAL(19, 4) DEFAULT NULL;
    TicketOperationId               RAW(32) DEFAULT '9E41BC45061A4C36ACCD47CBCD171E37';
    TicketStatusId                  NVARCHAR2(128) DEFAULT NULL;
    --TerminalCount                   INT DEFAULT NULL;
BEGIN
    IF LoyaltyCardIdValue IS NOT NULL THEN
        SELECT EXPIRATIONDATE
        INTO LoyaltyCardExpirationDate
        FROM LOYALTYCARD
        WHERE CARDID = LoyaltyCardIdValue;

        IF LoyaltyCardExpirationDate <= SYSDATE THEN
            RAISE_APPLICATION_ERROR(-20001, 'The loyalty card has expired or not exists');
        END IF;

        SELECT CARDSTATUS
        INTO LoyaltyCardStatusValue
        FROM LOYALTYCARD
            JOIN LOYALTYCARDSTATUS ON LOYALTYCARD.CARDSTATUSID = LOYALTYCARDSTATUS.CARDSTATUSID
        WHERE CARDID = LoyaltyCardIdValue;

        IF LoyaltyCardStatusValue       = 'Basic'       THEN LoyaltyCardBonusesPercents := 3;
        ELSIF LoyaltyCardStatusValue    = 'Premium'     THEN LoyaltyCardBonusesPercents := 7;
        ELSIF LoyaltyCardStatusValue    = 'VIP'         THEN LoyaltyCardBonusesPercents := 12;
        ELSIF LoyaltyCardStatusValue    = 'Employee'    THEN LoyaltyCardBonusesPercents := 50;
        ELSE RAISE_APPLICATION_ERROR(-20002, 'The loyalty card has invalid status');
        END IF;
    END IF;

    SELECT (TP.TICKETBASEPRICE * CHS.HALLSECTORMULTIPLIER)
    INTO TicketPriceValue
    FROM TICKET T
        JOIN MOVIESESSION MS ON T.MOVIESESSIONID = MS.MOVIESESSIONID
        JOIN TICKETPRICE TP ON MS.MOVIESESSIONID = TP.MOVIESESSIONID
        JOIN CINEMAHALLSECTOR CHS ON TP.HALLSECTORID = CHS.HALLSECTORID
    WHERE T.TICKETID = TicketIdValue AND ROWNUM < 2;

    IF TicketPriceValue IS NULL THEN
        RAISE_APPLICATION_ERROR(-20003, 'It is impossible to calculate the cost of the ticket');
    END IF;

    SELECT TICKETSTATUSID
    INTO TicketStatusId
    FROM TICKET
    WHERE TICKETID = TicketIdValue;

    IF TicketStatusId <> 'A0BCC9F546FE4E8395A5061992F1DFD4' THEN
        RAISE_APPLICATION_ERROR(-20004, 'The ticket is unavailable');
    END IF;

--     SELECT COUNT(*)
--     INTO TerminalCount
--     FROM CINEMATERMINAL
--     WHERE TERMINALID = TerminalIdValue;
--
--     IF TerminalCount = 0 THEN
--         RAISE_APPLICATION_ERROR(-20005, 'The terminal is not found');
--     END IF;

    INSERT INTO TICKETTRANSACTION
    VALUES (SYS_GUID(), SYSDATE, TicketIdValue, TicketOperationId, TerminalIdValue, LoyaltyCardIdValue);

    UPDATE TICKET
    SET TICKETSTATUSID = '91902FCC141340AEADA9DC7CA90C6A6F'
    WHERE TICKETID = TicketIdValue;

    DBMS_OUTPUT.PUT_LINE('Ticket successfully bought');

    IF LoyaltyCardIdValue IS NOT NULL THEN
        UPDATE LOYALTYCARD
        SET CURRENTBALANCE = CURRENTBALANCE + (TicketPriceValue * LoyaltyCardBonusesPercents / 100)
        WHERE CARDID = LoyaltyCardIdValue;

        UPDATE LOYALTYCARD
        SET TOTALBALANCE = TOTALBALANCE + (TicketPriceValue * LoyaltyCardBonusesPercents / 100)
        WHERE CARDID = LoyaltyCardIdValue;

        UPDATE LOYALTYCARD
        SET LASTUSEDDATE = SYSDATE
        WHERE CARDID = LoyaltyCardIdValue;

        DBMS_OUTPUT.PUT_LINE('Bonuses were added');
    END IF;

    COMMIT;

    EXCEPTION WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE(SQLERRM);
        ROLLBACK;
END;

-- Debug
CALL IssueTicket(
    TicketIdValue => '10BABA91E29540BBA9D19098FCD6DC15',
    TerminalIdValue => '9DF5CD97EF8F45948D32E1F3338168CC'
    );

CALL IssueTicket(
    TicketIdValue => 'D0C64525ABBA4FCBB748FF2C100D3BD7',
    TerminalIdValue => '2631FA6A12F9482484332A7988E146D8',
    LoyaltyCardIdValue => '4F17D4B9B3E5436F9320A89194868CFB'
    );

SELECT * FROM LOYALTYCARD ORDER BY EXPIRATIONDATE DESC;
SELECT * FROM CINEMATERMINAL;
SELECT
    TICKETID,
    TICKETSTATUSNAME
FROM TICKET
    JOIN TICKETSTATUS T on TICKET.TICKETSTATUSID = T.TICKETSTATUSID
WHERE TICKETSTATUSNAME = 'New';

SELECT
    TICKETID,
    TICKETSTATUSNAME
FROM TICKET
    JOIN TICKETSTATUS T on TICKET.TICKETSTATUSID = T.TICKETSTATUSID
WHERE TICKETID = '10BABA91E29540BBA9D19098FCD6DC15';

SELECT * FROM TICKETTRANSACTION WHERE LOYALTYCARDID IS NOT NULL;