package org.apache.ftpserver.usermanager.impl;

import java.net.InetAddress;
import java.security.cert.Certificate;

/* JADX INFO: loaded from: classes8.dex */
public class UserMetadata {
    private Certificate[] certificateChain;
    private InetAddress inetAddress;

    public Certificate[] getCertificateChain() {
        Certificate[] certificateArr = this.certificateChain;
        if (certificateArr != null) {
            return (Certificate[]) certificateArr.clone();
        }
        return null;
    }

    public InetAddress getInetAddress() {
        return this.inetAddress;
    }

    public void setCertificateChain(Certificate[] certificateArr) {
        if (certificateArr != null) {
            this.certificateChain = (Certificate[]) certificateArr.clone();
        } else {
            this.certificateChain = null;
        }
    }

    public void setInetAddress(InetAddress inetAddress) {
        this.inetAddress = inetAddress;
    }
}
