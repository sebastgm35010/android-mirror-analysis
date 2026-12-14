package org.apache.mina.transport.socket;

import org.apache.mina.core.session.IoSessionConfig;

/* JADX INFO: loaded from: classes8.dex */
public interface DatagramSessionConfig extends IoSessionConfig {
    int getReceiveBufferSize();

    int getSendBufferSize();

    int getTrafficClass();

    boolean isBroadcast();

    boolean isCloseOnPortUnreachable();

    boolean isReuseAddress();

    void setBroadcast(boolean z6);

    void setCloseOnPortUnreachable(boolean z6);

    void setReceiveBufferSize(int i7);

    void setReuseAddress(boolean z6);

    void setSendBufferSize(int i7);

    void setTrafficClass(int i7);
}
