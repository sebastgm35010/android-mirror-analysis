package org.apache.mina.transport.socket.nio;

import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.FileRegion;
import org.apache.mina.core.polling.AbstractPollingIoProcessor;
import org.apache.mina.core.session.SessionState;

/* JADX INFO: loaded from: classes8.dex */
public final class NioProcessor extends AbstractPollingIoProcessor<NioSession> {
    private Selector selector;
    private SelectorProvider selectorProvider;

    protected static class IoSessionIterator<NioSession> implements Iterator<NioSession> {
        private final Iterator<SelectionKey> iterator;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public NioSession next() {
            return (NioSession) this.iterator.next().attachment();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }

        private IoSessionIterator(Set<SelectionKey> set) {
            this.iterator = set.iterator();
        }
    }

    public NioProcessor(Executor executor) {
        super(executor);
        this.selectorProvider = null;
        try {
            this.selector = Selector.open();
        } catch (IOException e7) {
            throw new RuntimeIoException("Failed to open a selector.", e7);
        }
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected Iterator<NioSession> allSessions() {
        return new IoSessionIterator(this.selector.keys());
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected void doDispose() throws Exception {
        this.selector.close();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected boolean isBrokenConnection() throws IOException {
        boolean z6;
        synchronized (this.selector) {
            try {
                z6 = false;
                for (SelectionKey selectionKey : this.selector.keys()) {
                    SelectableChannel selectableChannelChannel = selectionKey.channel();
                    if (!(selectableChannelChannel instanceof DatagramChannel) || ((DatagramChannel) selectableChannelChannel).isConnected()) {
                        if (!(selectableChannelChannel instanceof SocketChannel) || ((SocketChannel) selectableChannelChannel).isConnected()) {
                        }
                    }
                    selectionKey.cancel();
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected boolean isSelectorEmpty() {
        return this.selector.keys().isEmpty();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected void registerNewSelector() throws IOException {
        synchronized (this.selector) {
            try {
                Set<SelectionKey> setKeys = this.selector.keys();
                SelectorProvider selectorProvider = this.selectorProvider;
                Selector selectorOpen = selectorProvider == null ? Selector.open() : selectorProvider.openSelector();
                for (SelectionKey selectionKey : setKeys) {
                    SelectableChannel selectableChannelChannel = selectionKey.channel();
                    NioSession nioSession = (NioSession) selectionKey.attachment();
                    nioSession.setSelectionKey(selectableChannelChannel.register(selectorOpen, selectionKey.interestOps(), nioSession));
                }
                this.selector.close();
                this.selector = selectorOpen;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected int select(long j7) throws Exception {
        return this.selector.select(j7);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected Iterator<NioSession> selectedSessions() {
        return new IoSessionIterator(this.selector.selectedKeys());
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected void wakeup() {
        this.wakeupCalled.getAndSet(true);
        this.selector.wakeup();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public void destroy(NioSession nioSession) throws Exception {
        ByteChannel channel = nioSession.getChannel();
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey != null) {
            selectionKey.cancel();
        }
        if (channel.isOpen()) {
            channel.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public SessionState getState(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey == null) {
            return SessionState.OPENING;
        }
        return selectionKey.isValid() ? SessionState.OPENED : SessionState.CLOSING;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public void init(NioSession nioSession) throws Exception {
        SelectableChannel selectableChannel = (SelectableChannel) nioSession.getChannel();
        selectableChannel.configureBlocking(false);
        nioSession.setSelectionKey(selectableChannel.register(this.selector, 1, nioSession));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public boolean isInterestedInRead(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return (selectionKey == null || !selectionKey.isValid() || (selectionKey.interestOps() & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public boolean isInterestedInWrite(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return (selectionKey == null || !selectionKey.isValid() || (selectionKey.interestOps() & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public boolean isReadable(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return selectionKey != null && selectionKey.isValid() && selectionKey.isReadable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public boolean isWritable(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return selectionKey != null && selectionKey.isValid() && selectionKey.isWritable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public int read(NioSession nioSession, IoBuffer ioBuffer) throws Exception {
        return nioSession.getChannel().read(ioBuffer.buf());
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected int select() throws Exception {
        return this.selector.select();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public void setInterestedInRead(NioSession nioSession, boolean z6) throws Exception {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey == null || !selectionKey.isValid()) {
            return;
        }
        int iInterestOps = selectionKey.interestOps();
        int i7 = z6 ? iInterestOps | 1 : iInterestOps & (-2);
        if (iInterestOps != i7) {
            selectionKey.interestOps(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public void setInterestedInWrite(NioSession nioSession, boolean z6) throws Exception {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey == null || !selectionKey.isValid()) {
            return;
        }
        int iInterestOps = selectionKey.interestOps();
        selectionKey.interestOps(z6 ? iInterestOps | 4 : iInterestOps & (-5));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public int transferFile(NioSession nioSession, FileRegion fileRegion, int i7) throws Exception {
        try {
            return (int) fileRegion.getFileChannel().transferTo(fileRegion.getPosition(), i7, nioSession.getChannel());
        } catch (IOException e7) {
            String message = e7.getMessage();
            if (message == null || !message.contains("temporarily unavailable")) {
                throw e7;
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    public int write(NioSession nioSession, IoBuffer ioBuffer, int i7) throws IOException {
        if (ioBuffer.remaining() <= i7) {
            return nioSession.getChannel().write(ioBuffer.buf());
        }
        int iLimit = ioBuffer.limit();
        ioBuffer.limit(ioBuffer.position() + i7);
        try {
            return nioSession.getChannel().write(ioBuffer.buf());
        } finally {
            ioBuffer.limit(iLimit);
        }
    }

    public NioProcessor(Executor executor, SelectorProvider selectorProvider) {
        super(executor);
        this.selectorProvider = null;
        try {
            if (selectorProvider == null) {
                this.selector = Selector.open();
            } else {
                this.selector = selectorProvider.openSelector();
            }
        } catch (IOException e7) {
            throw new RuntimeIoException("Failed to open a selector.", e7);
        }
    }
}
