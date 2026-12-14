package org.apache.mina.transport.socket.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.apache.mina.core.polling.AbstractPollingIoConnector;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.TransportMetadata;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.transport.socket.DefaultSocketSessionConfig;
import org.apache.mina.transport.socket.SocketConnector;
import org.apache.mina.transport.socket.SocketSessionConfig;

/* JADX INFO: loaded from: classes8.dex */
public final class NioSocketConnector extends AbstractPollingIoConnector<NioSession, SocketChannel> implements SocketConnector {
    private volatile Selector selector;

    private static class SocketChannelIterator implements Iterator<SocketChannel> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Iterator<SelectionKey> f59275i;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59275i.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f59275i.remove();
        }

        private SocketChannelIterator(Collection<SelectionKey> collection) {
            this.f59275i = collection.iterator();
        }

        @Override // java.util.Iterator
        public SocketChannel next() {
            return (SocketChannel) this.f59275i.next().channel();
        }
    }

    public NioSocketConnector() {
        super(new DefaultSocketSessionConfig(), NioProcessor.class);
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected Iterator<SocketChannel> allHandles() {
        return new SocketChannelIterator(this.selector.keys());
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected void destroy() throws Exception {
        if (this.selector != null) {
            this.selector.close();
        }
    }

    @Override // org.apache.mina.core.service.IoService
    public TransportMetadata getTransportMetadata() {
        return NioSocketSession.METADATA;
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected void init() throws Exception {
        this.selector = Selector.open();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected /* bridge */ /* synthetic */ AbstractIoSession newSession(IoProcessor ioProcessor, SocketChannel socketChannel) throws Exception {
        return newSession2((IoProcessor<NioSession>) ioProcessor, socketChannel);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected int select(int i7) throws Exception {
        return this.selector.select(i7);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected Iterator<SocketChannel> selectedHandles() {
        return new SocketChannelIterator(this.selector.selectedKeys());
    }

    @Override // org.apache.mina.transport.socket.SocketConnector
    public void setDefaultRemoteAddress(InetSocketAddress inetSocketAddress) {
        super.setDefaultRemoteAddress((SocketAddress) inetSocketAddress);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    protected void wakeup() {
        this.selector.wakeup();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public void close(SocketChannel socketChannel) throws Exception {
        SelectionKey selectionKeyKeyFor = socketChannel.keyFor(this.selector);
        if (selectionKeyKeyFor != null) {
            selectionKeyKeyFor.cancel();
        }
        socketChannel.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public boolean connect(SocketChannel socketChannel, SocketAddress socketAddress) throws Exception {
        return socketChannel.connect(socketAddress);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public boolean finishConnect(SocketChannel socketChannel) throws Exception {
        if (!socketChannel.finishConnect()) {
            return false;
        }
        SelectionKey selectionKeyKeyFor = socketChannel.keyFor(this.selector);
        if (selectionKeyKeyFor == null) {
            return true;
        }
        selectionKeyKeyFor.cancel();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public AbstractPollingIoConnector<NioSession, SocketChannel>.ConnectionRequest getConnectionRequest(SocketChannel socketChannel) {
        SelectionKey selectionKeyKeyFor = socketChannel.keyFor(this.selector);
        if (selectionKeyKeyFor == null || !selectionKeyKeyFor.isValid()) {
            return null;
        }
        return (AbstractPollingIoConnector.ConnectionRequest) selectionKeyKeyFor.attachment();
    }

    @Override // org.apache.mina.core.service.AbstractIoConnector, org.apache.mina.core.service.IoConnector
    public InetSocketAddress getDefaultRemoteAddress() {
        return (InetSocketAddress) super.getDefaultRemoteAddress();
    }

    @Override // org.apache.mina.core.service.IoService
    public SocketSessionConfig getSessionConfig() {
        return (SocketSessionConfig) this.sessionConfig;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public SocketChannel newHandle(SocketAddress socketAddress) throws Exception {
        SocketChannel socketChannelOpen = SocketChannel.open();
        int receiveBufferSize = getSessionConfig().getReceiveBufferSize();
        if (receiveBufferSize > 65535) {
            socketChannelOpen.socket().setReceiveBufferSize(receiveBufferSize);
        }
        if (socketAddress != null) {
            try {
                socketChannelOpen.socket().bind(socketAddress);
            } catch (IOException e7) {
                IOException iOException = new IOException("Error while binding on " + socketAddress + "\noriginal message : " + e7.getMessage());
                iOException.initCause(e7.getCause());
                socketChannelOpen.close();
                throw iOException;
            }
        }
        socketChannelOpen.configureBlocking(false);
        return socketChannelOpen;
    }

    /* JADX INFO: renamed from: newSession, reason: avoid collision after fix types in other method */
    protected NioSession newSession2(IoProcessor<NioSession> ioProcessor, SocketChannel socketChannel) {
        return new NioSocketSession(this, ioProcessor, socketChannel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoConnector
    public void register(SocketChannel socketChannel, AbstractPollingIoConnector<NioSession, SocketChannel>.ConnectionRequest connectionRequest) throws Exception {
        socketChannel.register(this.selector, 8, connectionRequest);
    }

    public NioSocketConnector(int i7) {
        super(new DefaultSocketSessionConfig(), NioProcessor.class, i7);
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    public NioSocketConnector(IoProcessor<NioSession> ioProcessor) {
        super(new DefaultSocketSessionConfig(), ioProcessor);
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    public NioSocketConnector(Executor executor, IoProcessor<NioSession> ioProcessor) {
        super(new DefaultSocketSessionConfig(), executor, ioProcessor);
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    public NioSocketConnector(Class<? extends IoProcessor<NioSession>> cls, int i7) {
        super(new DefaultSocketSessionConfig(), cls, i7);
    }

    public NioSocketConnector(Class<? extends IoProcessor<NioSession>> cls) {
        super(new DefaultSocketSessionConfig(), cls);
    }
}
