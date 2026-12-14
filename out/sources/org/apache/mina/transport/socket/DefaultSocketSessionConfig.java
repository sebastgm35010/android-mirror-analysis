package org.apache.mina.transport.socket;

import org.apache.mina.core.service.IoService;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultSocketSessionConfig extends AbstractSocketSessionConfig {
    private static final boolean DEFAULT_KEEP_ALIVE = false;
    private static final boolean DEFAULT_OOB_INLINE = false;
    private static final boolean DEFAULT_REUSE_ADDRESS = false;
    private static final int DEFAULT_SO_LINGER = -1;
    private static final boolean DEFAULT_TCP_NO_DELAY = false;
    private static final int DEFAULT_TRAFFIC_CLASS = 0;
    private boolean defaultReuseAddress;
    protected IoService parent;
    private boolean reuseAddress;
    private int receiveBufferSize = -1;
    private int sendBufferSize = -1;
    private int trafficClass = 0;
    private boolean keepAlive = false;
    private boolean oobInline = false;
    private int soLinger = -1;
    private boolean tcpNoDelay = false;

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public int getReceiveBufferSize() {
        return this.receiveBufferSize;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public int getSendBufferSize() {
        return this.sendBufferSize;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public int getSoLinger() {
        return this.soLinger;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public int getTrafficClass() {
        return this.trafficClass;
    }

    public void init(IoService ioService) {
        this.parent = ioService;
        if (ioService instanceof SocketAcceptor) {
            this.defaultReuseAddress = true;
        } else {
            this.defaultReuseAddress = false;
        }
        this.reuseAddress = this.defaultReuseAddress;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public boolean isKeepAlive() {
        return this.keepAlive;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isKeepAliveChanged() {
        return this.keepAlive;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public boolean isOobInline() {
        return this.oobInline;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isOobInlineChanged() {
        return this.oobInline;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isReceiveBufferSizeChanged() {
        return this.receiveBufferSize != -1;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public boolean isReuseAddress() {
        return this.reuseAddress;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isReuseAddressChanged() {
        return this.reuseAddress != this.defaultReuseAddress;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isSendBufferSizeChanged() {
        return this.sendBufferSize != -1;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isSoLingerChanged() {
        return this.soLinger != -1;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isTcpNoDelayChanged() {
        return this.tcpNoDelay;
    }

    @Override // org.apache.mina.transport.socket.AbstractSocketSessionConfig
    protected boolean isTrafficClassChanged() {
        return this.trafficClass != 0;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setKeepAlive(boolean z6) {
        this.keepAlive = z6;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setOobInline(boolean z6) {
        this.oobInline = z6;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setReceiveBufferSize(int i7) {
        this.receiveBufferSize = i7;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setReuseAddress(boolean z6) {
        this.reuseAddress = z6;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setSendBufferSize(int i7) {
        this.sendBufferSize = i7;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setSoLinger(int i7) {
        this.soLinger = i7;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setTcpNoDelay(boolean z6) {
        this.tcpNoDelay = z6;
    }

    @Override // org.apache.mina.transport.socket.SocketSessionConfig
    public void setTrafficClass(int i7) {
        this.trafficClass = i7;
    }
}
