package org.apache.ftpserver;

import org.apache.ftpserver.ftplet.FtpException;

/* JADX INFO: loaded from: classes8.dex */
public interface FtpServer {
    boolean isStopped();

    boolean isSuspended();

    void resume();

    void start() throws FtpException;

    void stop();

    void suspend();
}
