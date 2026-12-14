package org.apache.ftpserver;

import org.apache.ftpserver.impl.DefaultConnectionConfig;

/* JADX INFO: loaded from: classes8.dex */
public class ConnectionConfigFactory {
    private int maxLogins = 10;
    private boolean anonymousLoginEnabled = true;
    private int maxAnonymousLogins = 10;
    private int maxLoginFailures = 3;
    private int loginFailureDelay = 500;
    private int maxThreads = 0;

    public ConnectionConfig createConnectionConfig() {
        return new DefaultConnectionConfig(this.anonymousLoginEnabled, this.loginFailureDelay, this.maxLogins, this.maxAnonymousLogins, this.maxLoginFailures, this.maxThreads);
    }

    public int getLoginFailureDelay() {
        return this.loginFailureDelay;
    }

    public int getMaxAnonymousLogins() {
        return this.maxAnonymousLogins;
    }

    public int getMaxLoginFailures() {
        return this.maxLoginFailures;
    }

    public int getMaxLogins() {
        return this.maxLogins;
    }

    public int getMaxThreads() {
        return this.maxThreads;
    }

    public boolean isAnonymousLoginEnabled() {
        return this.anonymousLoginEnabled;
    }

    public void setAnonymousLoginEnabled(boolean z6) {
        this.anonymousLoginEnabled = z6;
    }

    public void setLoginFailureDelay(int i7) {
        this.loginFailureDelay = i7;
    }

    public void setMaxAnonymousLogins(int i7) {
        this.maxAnonymousLogins = i7;
    }

    public void setMaxLoginFailures(int i7) {
        this.maxLoginFailures = i7;
    }

    public void setMaxLogins(int i7) {
        this.maxLogins = i7;
    }

    public void setMaxThreads(int i7) {
        this.maxThreads = i7;
    }
}
