package org.apache.ftpserver.usermanager;

import java.security.SecureRandom;
import org.apache.ftpserver.util.EncryptUtils;

/* JADX INFO: loaded from: classes8.dex */
public class SaltedPasswordEncryptor implements PasswordEncryptor {
    private static final int HASH_ITERATIONS = 1000;
    private static final int MAX_SEED = 99999999;
    private SecureRandom rnd = new SecureRandom();

    private String encrypt(String str, String str2) {
        String strEncryptMD5 = str2 + str;
        for (int i7 = 0; i7 < 1000; i7++) {
            strEncryptMD5 = EncryptUtils.encryptMD5(strEncryptMD5);
        }
        return str2 + ":" + strEncryptMD5;
    }

    @Override // org.apache.ftpserver.usermanager.PasswordEncryptor
    public boolean matches(String str, String str2) {
        if (str2 == null) {
            throw new NullPointerException("storedPassword can not be null");
        }
        if (str == null) {
            throw new NullPointerException("passwordToCheck can not be null");
        }
        int iIndexOf = str2.indexOf(58);
        if (iIndexOf >= 1) {
            return encrypt(str, str2.substring(0, iIndexOf)).equalsIgnoreCase(str2);
        }
        throw new IllegalArgumentException("stored password does not contain salt");
    }

    @Override // org.apache.ftpserver.usermanager.PasswordEncryptor
    public String encrypt(String str) {
        return encrypt(str, Integer.toString(this.rnd.nextInt(MAX_SEED)));
    }
}
