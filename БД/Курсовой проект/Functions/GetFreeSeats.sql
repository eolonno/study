CREATE OR REPLACE FUNCTION GetFreeSeats
    RETURN CLOB
IS
    PRAGMA AUTONOMOUS_TRANSACTION;
    Response CLOB;
BEGIN

    TrafficCop(XMLTYPE(
        ' <Request>
                <RequestType>SELECT</RequestType>
                <Select>
                SELECT
                    C.SEATID,
                    C.ROWNUMBER,
                    C.SEATNUMBER,
                    C3.CINEMANAME,
                    C2.HALLNAME
                FROM CINEMAHALLSEAT C
                    JOIN CINEMAHALL C2 on C.HALLID = C2.HALLID
                    JOIN CINEMA C3 on C3.CINEMAID = C2.CINEMAID
                    RIGHT OUTER JOIN TICKET T on C.SEATID = T.SEATID
                </Select>
            </Request>'),
        Response);

    RETURN Response;
END;

SELECT GetFreeSeats FROM DUAL;

