package org.apache.ftpserver.ssl;

import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes8.dex */
public interface SslConfiguration {
    ClientAuth getClientAuth();

    String[] getEnabledCipherSuites();

    SSLContext getSSLContext() throws GeneralSecurityException;

    SSLContext getSSLContext(String str) throws GeneralSecurityException;

    SSLSocketFactory getSocketFactory() throws GeneralSecurityException;
}
