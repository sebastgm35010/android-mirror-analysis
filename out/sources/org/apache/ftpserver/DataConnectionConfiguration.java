package org.apache.ftpserver;

import org.apache.ftpserver.ssl.SslConfiguration;

/* JADX INFO: loaded from: classes8.dex */
public interface DataConnectionConfiguration {
    String getActiveLocalAddress();

    int getActiveLocalPort();

    int getIdleTime();

    String getPassiveAddress();

    String getPassiveExernalAddress();

    String getPassivePorts();

    SslConfiguration getSslConfiguration();

    boolean isActiveEnabled();

    boolean isActiveIpCheck();

    boolean isImplicitSsl();

    boolean isPassiveIpCheck();

    void releasePassivePort(int i7);

    int requestPassivePort();
}
