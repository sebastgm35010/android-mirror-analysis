package org.apache.ftpserver.usermanager.impl;

import org.apache.ftpserver.ftplet.AuthorizationRequest;

/* JADX INFO: loaded from: classes8.dex */
public class ConcurrentLoginRequest implements AuthorizationRequest {
    private final int concurrentLogins;
    private final int concurrentLoginsFromThisIP;
    private int maxConcurrentLogins = 0;
    private int maxConcurrentLoginsPerIP = 0;

    public ConcurrentLoginRequest(int i7, int i8) {
        this.concurrentLogins = i7;
        this.concurrentLoginsFromThisIP = i8;
    }

    public int getConcurrentLogins() {
        return this.concurrentLogins;
    }

    public int getConcurrentLoginsFromThisIP() {
        return this.concurrentLoginsFromThisIP;
    }

    public int getMaxConcurrentLogins() {
        return this.maxConcurrentLogins;
    }

    public int getMaxConcurrentLoginsPerIP() {
        return this.maxConcurrentLoginsPerIP;
    }

    void setMaxConcurrentLogins(int i7) {
        this.maxConcurrentLogins = i7;
    }

    void setMaxConcurrentLoginsPerIP(int i7) {
        this.maxConcurrentLoginsPerIP = i7;
    }
}
