package org.apache.ftpserver.ftplet;

/* JADX INFO: loaded from: classes8.dex */
public interface FileSystemFactory {
    FileSystemView createFileSystemView(User user) throws FtpException;
}
