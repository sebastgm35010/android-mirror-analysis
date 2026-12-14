package org.apache.ftpserver.ssl.impl;

import java.net.Socket;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManager;
import javax.net.ssl.X509KeyManager;

/* JADX INFO: loaded from: classes8.dex */
public final class AliasKeyManager implements X509KeyManager {
    private final X509KeyManager delegate;
    private final String serverKeyAlias;

    public AliasKeyManager(KeyManager keyManager, String str) {
        this.delegate = (X509KeyManager) keyManager;
        this.serverKeyAlias = str;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
        return this.delegate.chooseClientAlias(strArr, principalArr, socket);
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
        String str2 = this.serverKeyAlias;
        if (str2 == null) {
            return this.delegate.chooseServerAlias(str, principalArr, socket);
        }
        PrivateKey privateKey = this.delegate.getPrivateKey(str2);
        if (privateKey == null || !privateKey.getAlgorithm().equals(str)) {
            return null;
        }
        return this.serverKeyAlias;
    }

    @Override // javax.net.ssl.X509KeyManager
    public X509Certificate[] getCertificateChain(String str) {
        return this.delegate.getCertificateChain(str);
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getClientAliases(String str, Principal[] principalArr) {
        return this.delegate.getClientAliases(str, principalArr);
    }

    @Override // javax.net.ssl.X509KeyManager
    public PrivateKey getPrivateKey(String str) {
        return this.delegate.getPrivateKey(str);
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getServerAliases(String str, Principal[] principalArr) {
        return this.delegate.getServerAliases(str, principalArr);
    }
}
