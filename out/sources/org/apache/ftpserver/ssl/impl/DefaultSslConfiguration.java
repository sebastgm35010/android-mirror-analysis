package org.apache.ftpserver.ssl.impl;

import java.security.GeneralSecurityException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import org.apache.ftpserver.ssl.ClientAuth;
import org.apache.ftpserver.ssl.SslConfiguration;
import org.apache.ftpserver.util.ClassUtils;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultSslConfiguration implements SslConfiguration {
    private final ClientAuth clientAuth;
    private final String[] enabledCipherSuites;
    private final String keyAlias;
    private final KeyManagerFactory keyManagerFactory;
    private final SSLSocketFactory socketFactory;
    private final SSLContext sslContext;
    private String sslProtocol;
    private final TrustManagerFactory trustManagerFactory;

    public DefaultSslConfiguration(KeyManagerFactory keyManagerFactory, TrustManagerFactory trustManagerFactory, ClientAuth clientAuth, String str, String[] strArr, String str2) throws GeneralSecurityException {
        this.clientAuth = clientAuth;
        this.enabledCipherSuites = strArr;
        this.keyAlias = str2;
        this.keyManagerFactory = keyManagerFactory;
        this.sslProtocol = str;
        this.trustManagerFactory = trustManagerFactory;
        SSLContext sSLContextInitContext = initContext();
        this.sslContext = sSLContextInitContext;
        this.socketFactory = sSLContextInitContext.getSocketFactory();
    }

    private SSLContext initContext() throws GeneralSecurityException {
        KeyManager[] keyManagers = this.keyManagerFactory.getKeyManagers();
        for (int i7 = 0; i7 < keyManagers.length; i7++) {
            if (ClassUtils.extendsClass(keyManagers[i7].getClass(), "javax.net.ssl.X509ExtendedKeyManager")) {
                keyManagers[i7] = new ExtendedAliasKeyManager(keyManagers[i7], this.keyAlias);
            } else {
                KeyManager keyManager = keyManagers[i7];
                if (keyManager instanceof X509KeyManager) {
                    keyManagers[i7] = new AliasKeyManager(keyManager, this.keyAlias);
                }
            }
        }
        SSLContext sSLContext = SSLContext.getInstance(this.sslProtocol);
        sSLContext.init(keyManagers, this.trustManagerFactory.getTrustManagers(), null);
        return sSLContext;
    }

    @Override // org.apache.ftpserver.ssl.SslConfiguration
    public ClientAuth getClientAuth() {
        return this.clientAuth;
    }

    @Override // org.apache.ftpserver.ssl.SslConfiguration
    public String[] getEnabledCipherSuites() {
        String[] strArr = this.enabledCipherSuites;
        if (strArr != null) {
            return (String[]) strArr.clone();
        }
        return null;
    }

    @Override // org.apache.ftpserver.ssl.SslConfiguration
    public SSLContext getSSLContext(String str) throws GeneralSecurityException {
        return this.sslContext;
    }

    @Override // org.apache.ftpserver.ssl.SslConfiguration
    public SSLSocketFactory getSocketFactory() throws GeneralSecurityException {
        return this.socketFactory;
    }

    @Override // org.apache.ftpserver.ssl.SslConfiguration
    public SSLContext getSSLContext() throws GeneralSecurityException {
        return getSSLContext(this.sslProtocol);
    }
}
