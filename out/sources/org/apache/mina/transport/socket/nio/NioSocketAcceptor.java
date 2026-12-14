package org.apache.mina.transport.socket.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.SocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.apache.mina.core.polling.AbstractPollingIoAcceptor;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.TransportMetadata;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.transport.socket.DefaultSocketSessionConfig;
import org.apache.mina.transport.socket.SocketAcceptor;

/* JADX INFO: loaded from: classes8.dex */
public final class NioSocketAcceptor extends AbstractPollingIoAcceptor<NioSession, ServerSocketChannel> implements SocketAcceptor {
    private volatile Selector selector;
    private volatile SelectorProvider selectorProvider;

    private static class ServerSocketChannelIterator implements Iterator<ServerSocketChannel> {
        private final Iterator<SelectionKey> iterator;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }

        private ServerSocketChannelIterator(Collection<SelectionKey> collection) {
            this.iterator = collection.iterator();
        }

        @Override // java.util.Iterator
        public ServerSocketChannel next() {
            SelectionKey next = this.iterator.next();
            if (next.isValid() && next.isAcceptable()) {
                return (ServerSocketChannel) next.channel();
            }
            return null;
        }
    }

    public NioSocketAcceptor() {
        super(new DefaultSocketSessionConfig(), NioProcessor.class);
        this.selectorProvider = null;
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    protected /* bridge */ /* synthetic */ AbstractIoSession accept(IoProcessor ioProcessor, ServerSocketChannel serverSocketChannel) throws Exception {
        return accept2((IoProcessor<NioSession>) ioProcessor, serverSocketChannel);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    protected void destroy() throws Exception {
        if (this.selector != null) {
            this.selector.close();
        }
    }

    @Override // org.apache.mina.core.service.IoService
    public TransportMetadata getTransportMetadata() {
        return NioSocketSession.METADATA;
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    protected void init() throws Exception {
        this.selector = Selector.open();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    protected int select() throws Exception {
        return this.selector.select();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    protected Iterator<ServerSocketChannel> selectedHandles() {
        return new ServerSocketChannelIterator(this.selector.selectedKeys());
    }

    @Override // org.apache.mina.transport.socket.SocketAcceptor
    public void setDefaultLocalAddress(InetSocketAddress inetSocketAddress) {
        setDefaultLocalAddress((SocketAddress) inetSocketAddress);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    protected void wakeup() {
        this.selector.wakeup();
    }

    /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
    protected NioSession accept2(IoProcessor<NioSession> ioProcessor, ServerSocketChannel serverSocketChannel) throws Exception {
        SocketChannel socketChannelAccept;
        SelectionKey selectionKeyKeyFor = serverSocketChannel != null ? serverSocketChannel.keyFor(this.selector) : null;
        if (selectionKeyKeyFor == null || !selectionKeyKeyFor.isValid() || !selectionKeyKeyFor.isAcceptable() || (socketChannelAccept = serverSocketChannel.accept()) == null) {
            return null;
        }
        return new NioSocketSession(this, ioProcessor, socketChannelAccept);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    public void close(ServerSocketChannel serverSocketChannel) throws Exception {
        SelectionKey selectionKeyKeyFor = serverSocketChannel.keyFor(this.selector);
        if (selectionKeyKeyFor != null) {
            selectionKeyKeyFor.cancel();
        }
        serverSocketChannel.close();
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor, org.apache.mina.core.service.IoAcceptor
    public InetSocketAddress getDefaultLocalAddress() {
        return (InetSocketAddress) super.getDefaultLocalAddress();
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor, org.apache.mina.core.service.IoAcceptor
    public InetSocketAddress getLocalAddress() {
        return (InetSocketAddress) super.getLocalAddress();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    protected void init(SelectorProvider selectorProvider) throws Exception {
        this.selectorProvider = selectorProvider;
        if (selectorProvider == null) {
            this.selector = Selector.open();
        } else {
            this.selector = selectorProvider.openSelector();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    public SocketAddress localAddress(ServerSocketChannel serverSocketChannel) throws Exception {
        return serverSocketChannel.socket().getLocalSocketAddress();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoAcceptor
    public ServerSocketChannel open(SocketAddress socketAddress) throws Exception {
        ServerSocketChannel serverSocketChannelOpenServerSocketChannel = this.selectorProvider != null ? this.selectorProvider.openServerSocketChannel() : ServerSocketChannel.open();
        try {
            serverSocketChannelOpenServerSocketChannel.configureBlocking(false);
            ServerSocket serverSocketSocket = serverSocketChannelOpenServerSocketChannel.socket();
            serverSocketSocket.setReuseAddress(isReuseAddress());
            try {
                serverSocketSocket.bind(socketAddress, getBacklog());
                serverSocketChannelOpenServerSocketChannel.register(this.selector, 16);
                return serverSocketChannelOpenServerSocketChannel;
            } catch (IOException e7) {
                IOException iOException = new IOException("Error while binding on " + socketAddress + "\noriginal message : " + e7.getMessage());
                iOException.initCause(e7.getCause());
                serverSocketChannelOpenServerSocketChannel.close();
                throw iOException;
            }
        } catch (Throwable th) {
            close(serverSocketChannelOpenServerSocketChannel);
            throw th;
        }
    }

    public NioSocketAcceptor(int i7) {
        super(new DefaultSocketSessionConfig(), NioProcessor.class, i7);
        this.selectorProvider = null;
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    public NioSocketAcceptor(IoProcessor<NioSession> ioProcessor) {
        super(new DefaultSocketSessionConfig(), ioProcessor);
        this.selectorProvider = null;
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    public NioSocketAcceptor(Executor executor, IoProcessor<NioSession> ioProcessor) {
        super(new DefaultSocketSessionConfig(), executor, ioProcessor);
        this.selectorProvider = null;
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
    }

    public NioSocketAcceptor(int i7, SelectorProvider selectorProvider) {
        super(new DefaultSocketSessionConfig(), NioProcessor.class, i7, selectorProvider);
        this.selectorProvider = null;
        ((DefaultSocketSessionConfig) getSessionConfig()).init(this);
        this.selectorProvider = selectorProvider;
    }
}
