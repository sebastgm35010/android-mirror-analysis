package org.apache.ftpserver.impl;

import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import org.apache.ftpserver.ConnectionConfig;
import org.apache.ftpserver.command.CommandFactory;
import org.apache.ftpserver.ftplet.FtpletContext;
import org.apache.ftpserver.ftpletcontainer.FtpletContainer;
import org.apache.ftpserver.listener.Listener;
import org.apache.ftpserver.message.MessageResource;

/* JADX INFO: loaded from: classes8.dex */
public interface FtpServerContext extends FtpletContext {
    void dispose();

    CommandFactory getCommandFactory();

    ConnectionConfig getConnectionConfig();

    FtpletContainer getFtpletContainer();

    Listener getListener(String str);

    Map<String, Listener> getListeners();

    MessageResource getMessageResource();

    ThreadPoolExecutor getThreadPoolExecutor();
}
