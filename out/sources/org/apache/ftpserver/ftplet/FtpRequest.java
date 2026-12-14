package org.apache.ftpserver.ftplet;

/* JADX INFO: loaded from: classes8.dex */
public interface FtpRequest {
    String getArgument();

    String getCommand();

    long getReceivedTime();

    String getRequestLine();

    boolean hasArgument();
}
