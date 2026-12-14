package org.apache.ftpserver.impl;

import org.apache.ftpserver.ftplet.FtpFile;

/* JADX INFO: loaded from: classes8.dex */
public interface FileObserver {
    void notifyDelete(FtpIoSession ftpIoSession, FtpFile ftpFile);

    void notifyDownload(FtpIoSession ftpIoSession, FtpFile ftpFile, long j7);

    void notifyMkdir(FtpIoSession ftpIoSession, FtpFile ftpFile);

    void notifyRmdir(FtpIoSession ftpIoSession, FtpFile ftpFile);

    void notifyUpload(FtpIoSession ftpIoSession, FtpFile ftpFile, long j7);
}
