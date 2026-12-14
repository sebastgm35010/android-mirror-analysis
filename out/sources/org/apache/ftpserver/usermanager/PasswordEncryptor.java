package org.apache.ftpserver.usermanager;

/* JADX INFO: loaded from: classes8.dex */
public interface PasswordEncryptor {
    String encrypt(String str);

    boolean matches(String str, String str2);
}
