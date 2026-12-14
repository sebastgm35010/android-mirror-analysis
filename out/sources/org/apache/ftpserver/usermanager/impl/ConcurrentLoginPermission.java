package org.apache.ftpserver.usermanager.impl;

import org.apache.ftpserver.ftplet.Authority;
import org.apache.ftpserver.ftplet.AuthorizationRequest;

/* JADX INFO: loaded from: classes8.dex */
public class ConcurrentLoginPermission implements Authority {
    private final int maxConcurrentLogins;
    private final int maxConcurrentLoginsPerIP;

    public ConcurrentLoginPermission(int i7, int i8) {
        this.maxConcurrentLogins = i7;
        this.maxConcurrentLoginsPerIP = i8;
    }

    @Override // org.apache.ftpserver.ftplet.Authority
    public AuthorizationRequest authorize(AuthorizationRequest authorizationRequest) {
        if (!(authorizationRequest instanceof ConcurrentLoginRequest)) {
            return null;
        }
        ConcurrentLoginRequest concurrentLoginRequest = (ConcurrentLoginRequest) authorizationRequest;
        int i7 = this.maxConcurrentLogins;
        if (i7 != 0 && i7 < concurrentLoginRequest.getConcurrentLogins()) {
            return null;
        }
        int i8 = this.maxConcurrentLoginsPerIP;
        if (i8 != 0 && i8 < concurrentLoginRequest.getConcurrentLoginsFromThisIP()) {
            return null;
        }
        concurrentLoginRequest.setMaxConcurrentLogins(this.maxConcurrentLogins);
        concurrentLoginRequest.setMaxConcurrentLoginsPerIP(this.maxConcurrentLoginsPerIP);
        return concurrentLoginRequest;
    }

    @Override // org.apache.ftpserver.ftplet.Authority
    public boolean canAuthorize(AuthorizationRequest authorizationRequest) {
        return authorizationRequest instanceof ConcurrentLoginRequest;
    }
}
