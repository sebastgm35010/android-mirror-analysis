package org.apache.ftpserver.impl;

import java.net.InetAddress;

/* JADX INFO: loaded from: classes8.dex */
public interface StatisticsObserver {
    void notifyCloseConnection();

    void notifyDelete();

    void notifyDownload();

    void notifyLogin(boolean z6);

    void notifyLoginFail(InetAddress inetAddress);

    void notifyLogout(boolean z6);

    void notifyMkdir();

    void notifyOpenConnection();

    void notifyRmdir();

    void notifyUpload();
}
