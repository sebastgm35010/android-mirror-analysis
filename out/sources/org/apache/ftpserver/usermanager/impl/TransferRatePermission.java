package org.apache.ftpserver.usermanager.impl;

import org.apache.ftpserver.ftplet.Authority;
import org.apache.ftpserver.ftplet.AuthorizationRequest;

/* JADX INFO: loaded from: classes8.dex */
public class TransferRatePermission implements Authority {
    private int maxDownloadRate;
    private int maxUploadRate;

    public TransferRatePermission(int i7, int i8) {
        this.maxDownloadRate = i7;
        this.maxUploadRate = i8;
    }

    @Override // org.apache.ftpserver.ftplet.Authority
    public AuthorizationRequest authorize(AuthorizationRequest authorizationRequest) {
        if (!(authorizationRequest instanceof TransferRateRequest)) {
            return null;
        }
        TransferRateRequest transferRateRequest = (TransferRateRequest) authorizationRequest;
        transferRateRequest.setMaxDownloadRate(this.maxDownloadRate);
        transferRateRequest.setMaxUploadRate(this.maxUploadRate);
        return transferRateRequest;
    }

    @Override // org.apache.ftpserver.ftplet.Authority
    public boolean canAuthorize(AuthorizationRequest authorizationRequest) {
        return authorizationRequest instanceof TransferRateRequest;
    }
}
