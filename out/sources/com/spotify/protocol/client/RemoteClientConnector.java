package com.spotify.protocol.client;

/* JADX INFO: loaded from: classes7.dex */
public interface RemoteClientConnector {

    public interface ConnectionCallback {
        void onConnected(RemoteClient remoteClient);

        void onConnectionFailed(Throwable th);
    }

    void connect(ConnectionCallback connectionCallback);

    void disconnect();
}
