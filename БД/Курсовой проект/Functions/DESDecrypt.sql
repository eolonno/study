CREATE OR REPLACE FUNCTION DESDecrypt(Data RAW)
    RETURN CLOB DETERMINISTIC
IS
    EncryptionType  PLS_INTEGER := DBMS_CRYPTO.ENCRYPT_DES
                                    + DBMS_CRYPTO.CHAIN_CBC
                                    + DBMS_CRYPTO.PAD_PKCS5;
    EncryptionKey   RAW (256) := UTL_RAW.CAST_TO_RAW('AAAAC3NzaC1lZDI1NTE5AAAAILn2AbJgiqCZgSdQ9w/f71M1YXcEffd3962cPzsj2nL7');
BEGIN
    RETURN UTL_RAW.CAST_TO_VARCHAR2(DBMS_CRYPTO.Decrypt(
                SRC => Data,
                TYP => EncryptionType,
                KEY => EncryptionKey
            ));
END;

SELECT DESDecrypt(DESEncrypt('DATA')) FROM DUAL;