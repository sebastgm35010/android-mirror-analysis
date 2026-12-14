package org.apache.ftpserver.ftplet;

/* JADX INFO: loaded from: classes8.dex */
public interface DataConnectionFactory {
    void closeDataConnection();

    boolean isSecure();

    DataConnection openConnection() throws Exception;
}
