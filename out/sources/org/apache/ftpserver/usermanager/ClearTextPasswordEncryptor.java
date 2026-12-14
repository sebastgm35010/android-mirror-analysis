package org.apache.ftpserver.usermanager;

/* JADX INFO: loaded from: classes8.dex */
public class ClearTextPasswordEncryptor implements PasswordEncryptor {
    @Override // org.apache.ftpserver.usermanager.PasswordEncryptor
    public String encrypt(String str) {
        return str;
    }

    @Override // org.apache.ftpserver.usermanager.PasswordEncryptor
    public boolean matches(String str, String str2) {
        if (str2 == null) {
            throw new NullPointerException("storedPassword can not be null");
        }
        if (str != null) {
            return str.equals(str2);
        }
        throw new NullPointerException("passwordToCheck can not be null");
    }
}
