-- MainReport based materialized view with monthly update
CREATE MATERIALIZED VIEW MonthlyReport
    BUILD IMMEDIATE
    REFRESH COMPLETE
    START WITH SYSDATE
    NEXT SYSDATE + 30
    AS SELECT * FROM MainReport;

CALL DBMS_MVIEW.REFRESH(LIST=>'MonthlyReport');

SELECT * FROM MonthlyReport;