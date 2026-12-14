package org.apache.ftpserver.ftplet;

/* JADX INFO: loaded from: classes8.dex */
public interface Authority {
    AuthorizationRequest authorize(AuthorizationRequest authorizationRequest);

    boolean canAuthorize(AuthorizationRequest authorizationRequest);
}
