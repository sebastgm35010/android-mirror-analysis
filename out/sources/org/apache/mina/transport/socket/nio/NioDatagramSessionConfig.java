package org.apache.mina.transport.socket.nio;

import java.net.SocketException;
import java.nio.channels.DatagramChannel;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.transport.socket.AbstractDatagramSessionConfig;

/* JADX INFO: loaded from: classes8.dex */
class NioDatagramSessionConfig extends AbstractDatagramSessionConfig {
    private final DatagramChannel channel;

    NioDatagramSessionConfig(DatagramChannel datagramChannel) {
        this.channel = datagramChannel;
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public int getReceiveBufferSize() {
        try {
            return this.channel.socket().getReceiveBufferSize();
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public int getSendBufferSize() {
        try {
            return this.channel.socket().getSendBufferSize();
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public int getTrafficClass() {
        try {
            return this.channel.socket().getTrafficClass();
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public boolean isBroadcast() {
        try {
            return this.channel.socket().getBroadcast();
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public boolean isReuseAddress() {
        try {
            return this.channel.socket().getReuseAddress();
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public void setBroadcast(boolean z6) {
        try {
            this.channel.socket().setBroadcast(z6);
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public void setReceiveBufferSize(int i7) {
        try {
            this.channel.socket().setReceiveBufferSize(i7);
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public void setReuseAddress(boolean z6) {
        try {
            this.channel.socket().setReuseAddress(z6);
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public void setSendBufferSize(int i7) {
        try {
            this.channel.socket().setSendBufferSize(i7);
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }

    @Override // org.apache.mina.transport.socket.DatagramSessionConfig
    public void setTrafficClass(int i7) {
        try {
            this.channel.socket().setTrafficClass(i7);
        } catch (SocketException e7) {
            throw new RuntimeIoException(e7);
        }
    }
}
