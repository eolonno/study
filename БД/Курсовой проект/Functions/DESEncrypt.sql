CREATE OR REPLACE FUNCTION DESEncrypt(Data CLOB)
    RETURN RAW DETERMINISTIC
IS
    EncryptionType  PLS_INTEGER := DBMS_CRYPTO.ENCRYPT_DES
                                    + DBMS_CRYPTO.CHAIN_CBC
                                    + DBMS_CRYPTO.PAD_PKCS5;
    EncryptionKey   RAW(256) := UTL_RAW.CAST_TO_RAW('AAAAC3NzaC1lZDI1NTE5AAAAILn2AbJgiqCZgSdQ9w/f71M1YXcEffd3962cPzsj2nL7');
BEGIN
    RETURN  DBMS_CRYPTO.ENCRYPT(
                SRC => UTL_RAW.CAST_TO_RAW(Data),
                TYP => EncryptionType,
                KEY => EncryptionKey
            );
END;

SELECT DESEncrypt('DATA') FROM DUAL;