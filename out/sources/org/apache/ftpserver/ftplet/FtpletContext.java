package org.apache.ftpserver.ftplet;

/* JADX INFO: loaded from: classes8.dex */
public interface FtpletContext {
    FileSystemFactory getFileSystemManager();

    FtpStatistics getFtpStatistics();

    Ftplet getFtplet(String str);

    UserManager getUserManager();
}
