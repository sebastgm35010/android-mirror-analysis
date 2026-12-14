package org.apache.ftpserver.impl;

import org.apache.ftpserver.DataConnectionConfiguration;
import org.apache.ftpserver.ssl.SslConfiguration;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultDataConnectionConfiguration implements DataConnectionConfiguration {
    private final boolean activeEnabled;
    private final boolean activeIpCheck;
    private final String activeLocalAddress;
    private final int activeLocalPort;
    private final int idleTime;
    private final boolean implicitSsl;
    private final String passiveAddress;
    private final String passiveExternalAddress;
    private final boolean passiveIpCheck;
    private final PassivePorts passivePorts;
    private final SslConfiguration ssl;

    public DefaultDataConnectionConfiguration(int i7, SslConfiguration sslConfiguration, boolean z6, boolean z7, String str, int i8, String str2, PassivePorts passivePorts, String str3, boolean z8, boolean z9) {
        this.idleTime = i7;
        this.ssl = sslConfiguration;
        this.activeEnabled = z6;
        this.activeIpCheck = z7;
        this.activeLocalAddress = str;
        this.activeLocalPort = i8;
        this.passiveAddress = str2;
        this.passivePorts = passivePorts;
        this.passiveExternalAddress = str3;
        this.passiveIpCheck = z8;
        this.implicitSsl = z9;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public String getActiveLocalAddress() {
        return this.activeLocalAddress;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public int getActiveLocalPort() {
        return this.activeLocalPort;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public int getIdleTime() {
        return this.idleTime;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public String getPassiveAddress() {
        return this.passiveAddress;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public String getPassiveExernalAddress() {
        return this.passiveExternalAddress;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public String getPassivePorts() {
        return this.passivePorts.toString();
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public SslConfiguration getSslConfiguration() {
        return this.ssl;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public boolean isActiveEnabled() {
        return this.activeEnabled;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public boolean isActiveIpCheck() {
        return this.activeIpCheck;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public boolean isImplicitSsl() {
        return this.implicitSsl;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public boolean isPassiveIpCheck() {
        return this.passiveIpCheck;
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public synchronized void releasePassivePort(int i7) {
        this.passivePorts.releasePort(i7);
    }

    @Override // org.apache.ftpserver.DataConnectionConfiguration
    public synchronized int requestPassivePort() {
        return this.passivePorts.reserveNextPort();
    }
}
