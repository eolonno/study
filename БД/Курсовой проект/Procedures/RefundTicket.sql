CREATE OR REPLACE PROCEDURE RefundTicket(
    TicketIdValue RAW,
    TerminalIdValue RAW
    )
AS
    LoyaltyCardStatusValue          NVARCHAR2(128) DEFAULT NULL;
    LoyaltyCardExpirationDate       DATE DEFAULT NULL;
    LoyaltyCardBonusesPercents      INT DEFAULT NULL;
    TicketPriceValue                DECIMAL(19, 4) DEFAULT NULL;
    LoyaltyCardIdValue              RAW(32);
    TicketOperationId               RAW(32) DEFAULT '436DEC11A7884650B0A8668BDAAE7E3C';
    TicketStatusIdValue             RAW(32);
BEGIN
    SELECT TICKETSTATUSID
    INTO TicketStatusIdValue
    FROM TICKET
    WHERE TICKETID = TicketIdValue;

    IF TicketStatusIdValue <> '91902FCC141340AEADA9DC7CA90C6A6F' THEN
        RAISE_APPLICATION_ERROR(-20006, 'Ticket is not bought');
    END IF;

    SELECT LOYALTYCARDID
    INTO LoyaltyCardIdValue
    FROM TICKETTRANSACTION
    WHERE TICKETID = TicketIdValue
    ORDER BY TRANSACTIONDATE DESC
    FETCH FIRST 1 ROW ONLY;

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

        SELECT (TP.TICKETBASEPRICE * CHS.HALLSECTORMULTIPLIER)
        INTO TicketPriceValue
        FROM TICKET T
            JOIN MOVIESESSION MS ON T.MOVIESESSIONID = MS.MOVIESESSIONID
            JOIN TICKETPRICE TP ON MS.MOVIESESSIONID = TP.MOVIESESSIONID
            JOIN CINEMAHALLSECTOR CHS ON TP.HALLSECTORID = CHS.HALLSECTORID
        WHERE T.TICKETID = TicketIdValue AND ROWNUM < 2;

        UPDATE LOYALTYCARD
        SET CURRENTBALANCE = CURRENTBALANCE - (TicketPriceValue * LoyaltyCardBonusesPercents / 100),
            TOTALBALANCE = TOTALBALANCE - (TicketPriceValue * LoyaltyCardBonusesPercents / 100),
            LASTUSEDDATE = SYSDATE
        WHERE CARDID = LoyaltyCardIdValue;

        DBMS_OUTPUT.PUT_LINE('Bonuses were removed');
    END IF;

    INSERT INTO TICKETTRANSACTION
    VALUES (SYS_GUID(), SYSDATE, TicketIdValue, TicketOperationId, TerminalIdValue, LoyaltyCardIdValue);

    UPDATE TICKET
    SET TICKETSTATUSID = 'B5359C1955634E8AA10325F5CC59200B'
    WHERE TICKETID = TicketIdValue;

    DBMS_OUTPUT.PUT_LINE('Ticket was returned');

    COMMIT;

    EXCEPTION WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE(SQLERRM);
END;

-- Debug
CALL RefundTicket(
    TicketIdValue => 'D0C64525ABBA4FCBB748FF2C100D3BD7',
    TerminalIdValue => 'E086C9504FC74826A9C4AC76D11FC44B'
    );

SELECT * FROM TICKETTRANSACTION
    JOIN TICKET ON TICKETTRANSACTION.TICKETID = TICKET.TICKETID
WHERE TICKET.TICKETID = '4BCC6C9F6CEA412EA29492C7313E0BB5';

SELECT * FROM TICKETTRANSACTION WHERE LOYALTYCARDID IS NOT NULL;
SELECT * FROM CINEMATERMINAL;
SELECT * FROM LOYALTYCARD WHERE CARDID = '4F17D4B9B3E5436F9320A89194868CFB';
SELECT
    TICKETID,
    TICKETSTATUSNAME
FROM TICKET
    JOIN TICKETSTATUS T on TICKET.TICKETSTATUSID = T.TICKETSTATUSID
WHERE TICKETID = '4BCC6C9F6CEA412EA29492C7313E0BB5';