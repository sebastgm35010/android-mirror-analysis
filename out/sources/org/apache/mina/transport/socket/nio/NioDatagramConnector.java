package org.apache.mina.transport.socket.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.DatagramChannel;
import java.util.Collections;
import java.util.Iterator;
import org.apache.mina.core.polling.AbstractPollingIoConnector;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.TransportMetadata;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.transport.socket.DatagramConnector;
import org.apache.mina.transport.socket.DatagramSessionConfig;
import org.apache.mina.transport.socket.DefaultDatagramSessionConfig;

/* JADX INFO: loaded from: classes8.dex */
public final class NioDatagramConnector extends AbstractPollingIoConnector<NioSession, DatagramChannel> implements DatagramConnector {
    public NioDatagramConnector() {
        super(new DefaultDatagramSessionConfig(), NioProcessor.class);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected Iterator<DatagramChannel> allHandles() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected void destroy() throws Exception {
    }

    @Override // org.apache.mina.core.service.IoService
    public TransportMetadata getTransportMetadata() {
        return NioDatagramSession.METADATA;
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected void init() throws Exception {
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected /* bridge */ /* synthetic */ AbstractIoSession newSession(IoProcessor ioProcessor, DatagramChannel datagramChannel) throws Exception {
        return newSession2((IoProcessor<NioSession>) ioProcessor, datagramChannel);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected int select(int i7) throws Exception {
        return 0;
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected Iterator<DatagramChannel> selectedHandles() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // org.apache.mina.transport.socket.DatagramConnector
    public void setDefaultRemoteAddress(InetSocketAddress inetSocketAddress) {
        super.setDefaultRemoteAddress((SocketAddress) inetSocketAddress);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected void wakeup() {
    }

    public NioDatagramConnector(int i7) {
        super(new DefaultDatagramSessionConfig(), NioProcessor.class, i7);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public void close(DatagramChannel datagramChannel) throws Exception {
        datagramChannel.disconnect();
        datagramChannel.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public boolean connect(DatagramChannel datagramChannel, SocketAddress socketAddress) throws Exception {
        datagramChannel.connect(socketAddress);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public boolean finishConnect(DatagramChannel datagramChannel) throws Exception {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public AbstractPollingIoConnector<NioSession, DatagramChannel>.ConnectionRequest getConnectionRequest(DatagramChannel datagramChannel) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.mina.core.service.AbstractIoConnector, org.apache.mina.core.service.IoConnector
    public InetSocketAddress getDefaultRemoteAddress() {
        return (InetSocketAddress) super.getDefaultRemoteAddress();
    }

    @Override // org.apache.mina.core.service.IoService
    public DatagramSessionConfig getSessionConfig() {
        return (DatagramSessionConfig) this.sessionConfig;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public DatagramChannel newHandle(SocketAddress socketAddress) throws Exception {
        DatagramChannel datagramChannelOpen = DatagramChannel.open();
        if (socketAddress != null) {
            try {
                try {
                    datagramChannelOpen.socket().bind(socketAddress);
                    setDefaultLocalAddress(socketAddress);
                } catch (IOException e7) {
                    IOException iOException = new IOException("Error while binding on " + socketAddress + "\noriginal message : " + e7.getMessage());
                    iOException.initCause(e7.getCause());
                    datagramChannelOpen.close();
                    throw iOException;
                }
            } catch (Exception e8) {
                datagramChannelOpen.close();
                throw e8;
            }
        }
        return datagramChannelOpen;
    }

    /* JADX INFO: renamed from: newSession, reason: avoid collision after fix types in other method */
    protected NioSession newSession2(IoProcessor<NioSession> ioProcessor, DatagramChannel datagramChannel) {
        NioDatagramSession nioDatagramSession = new NioDatagramSession(this, datagramChannel, ioProcessor);
        nioDatagramSession.getConfig().setAll(getSessionConfig());
        return nioDatagramSession;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public void register(DatagramChannel datagramChannel, AbstractPollingIoConnector<NioSession, DatagramChannel>.ConnectionRequest connectionRequest) throws Exception {
        throw new UnsupportedOperationException();
    }

    public NioDatagramConnector(IoProcessor<NioSession> ioProcessor) {
        super(new DefaultDatagramSessionConfig(), ioProcessor);
    }

    public NioDatagramConnector(Class<? extends IoProcessor<NioSession>> cls, int i7) {
        super(new DefaultDatagramSessionConfig(), cls, i7);
    }

    public NioDatagramConnector(Class<? extends IoProcessor<NioSession>> cls) {
        super(new DefaultDatagramSessionConfig(), cls);
    }
}
