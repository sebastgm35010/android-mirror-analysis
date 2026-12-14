package org.apache.ftpserver.usermanager.impl;

import org.apache.ftpserver.ftplet.AuthorizationRequest;

/* JADX INFO: loaded from: classes8.dex */
public class TransferRateRequest implements AuthorizationRequest {
    private int maxDownloadRate = 0;
    private int maxUploadRate = 0;

    public int getMaxDownloadRate() {
        return this.maxDownloadRate;
    }

    public int getMaxUploadRate() {
        return this.maxUploadRate;
    }

    public void setMaxDownloadRate(int i7) {
        this.maxDownloadRate = i7;
    }

    public void setMaxUploadRate(int i7) {
        this.maxUploadRate = i7;
    }
}
