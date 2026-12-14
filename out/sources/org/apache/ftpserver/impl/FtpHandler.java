package org.apache.ftpserver.impl;

import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.listener.Listener;
import org.apache.mina.core.session.IdleStatus;

/* JADX INFO: loaded from: classes8.dex */
public interface FtpHandler {
    void exceptionCaught(FtpIoSession ftpIoSession, Throwable th) throws Exception;

    void init(FtpServerContext ftpServerContext, Listener listener);

    void messageReceived(FtpIoSession ftpIoSession, FtpRequest ftpRequest) throws Exception;

    void messageSent(FtpIoSession ftpIoSession, FtpReply ftpReply) throws Exception;

    void sessionClosed(FtpIoSession ftpIoSession) throws Exception;

    void sessionCreated(FtpIoSession ftpIoSession) throws Exception;

    void sessionIdle(FtpIoSession ftpIoSession, IdleStatus idleStatus) throws Exception;

    void sessionOpened(FtpIoSession ftpIoSession) throws Exception;
}
