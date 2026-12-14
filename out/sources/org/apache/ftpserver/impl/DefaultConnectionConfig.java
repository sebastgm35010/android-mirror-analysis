package org.apache.ftpserver.impl;

import org.apache.ftpserver.ConnectionConfig;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultConnectionConfig implements ConnectionConfig {
    private final boolean anonymousLoginEnabled;
    private final int loginFailureDelay;
    private final int maxAnonymousLogins;
    private final int maxLoginFailures;
    private final int maxLogins;
    private final int maxThreads;

    public DefaultConnectionConfig() {
        this(true, 500, 10, 10, 3, 0);
    }

    @Override // org.apache.ftpserver.ConnectionConfig
    public int getLoginFailureDelay() {
        return this.loginFailureDelay;
    }

    @Override // org.apache.ftpserver.ConnectionConfig
    public int getMaxAnonymousLogins() {
        return this.maxAnonymousLogins;
    }

    @Override // org.apache.ftpserver.ConnectionConfig
    public int getMaxLoginFailures() {
        return this.maxLoginFailures;
    }

    @Override // org.apache.ftpserver.ConnectionConfig
    public int getMaxLogins() {
        return this.maxLogins;
    }

    @Override // org.apache.ftpserver.ConnectionConfig
    public int getMaxThreads() {
        return this.maxThreads;
    }

    @Override // org.apache.ftpserver.ConnectionConfig
    public boolean isAnonymousLoginEnabled() {
        return this.anonymousLoginEnabled;
    }

    public DefaultConnectionConfig(boolean z6, int i7, int i8, int i9, int i10, int i11) {
        this.anonymousLoginEnabled = z6;
        this.loginFailureDelay = i7;
        this.maxLogins = i8;
        this.maxAnonymousLogins = i9;
        this.maxLoginFailures = i10;
        this.maxThreads = i11;
    }
}
