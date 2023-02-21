CREATE OR REPLACE FUNCTION GetCurrentSessions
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
                    M.MOVIENAME,
                    MS.SESSIONDATE,
                    MS.SESSIONDURATION,
                    C2.HALLNAME,
                    MST.SESSIONTYPENAME
                FROM MovieSession MS
                    JOIN CINEMAHALL C2 on MS.HALLID = C2.HALLID
                    JOIN MOVIE M on MS.MOVIEID = M.MOVIEID
                    JOIN MOVIESESSIONTYPE MST on MS.SESSIONTYPEID = MST.SESSIONTYPEID
                WHERE SESSIONDATE > SYSDATE
                </Select>
            </Request>'),
        Response);

    RETURN Response;
END;

SELECT GetCurrentSessions FROM DUAL;