package org.apache.ftpserver.ftplet;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public interface DataConnection {
    long transferFromClient(FtpSession ftpSession, OutputStream outputStream) throws IOException;

    long transferToClient(FtpSession ftpSession, InputStream inputStream) throws IOException;

    void transferToClient(FtpSession ftpSession, String str) throws IOException;
}
