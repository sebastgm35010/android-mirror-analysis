package org.apache.ftpserver.usermanager.impl;

import org.apache.ftpserver.ftplet.AuthorizationRequest;

/* JADX INFO: loaded from: classes8.dex */
public class WriteRequest implements AuthorizationRequest {
    private String file;

    public WriteRequest() {
        this("/");
    }

    public String getFile() {
        return this.file;
    }

    public WriteRequest(String str) {
        this.file = str;
    }
}
