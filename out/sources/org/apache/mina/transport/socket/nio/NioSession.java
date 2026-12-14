package org.apache.mina.transport.socket.nio;

import java.nio.channels.ByteChannel;
import java.nio.channels.Channel;
import java.nio.channels.SelectionKey;
import org.apache.mina.core.filterchain.DefaultIoFilterChain;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.IoService;
import org.apache.mina.core.session.AbstractIoSession;

/* JADX INFO: loaded from: classes8.dex */
public abstract class NioSession extends AbstractIoSession {
    protected final Channel channel;
    private final IoFilterChain filterChain;
    private SelectionKey key;
    protected final IoProcessor<NioSession> processor;

    protected NioSession(IoProcessor<NioSession> ioProcessor, IoService ioService, Channel channel) {
        super(ioService);
        this.channel = channel;
        this.processor = ioProcessor;
        this.filterChain = new DefaultIoFilterChain(this);
    }

    abstract ByteChannel getChannel();

    @Override // org.apache.mina.core.session.IoSession
    public IoFilterChain getFilterChain() {
        return this.filterChain;
    }

    @Override // org.apache.mina.core.session.AbstractIoSession
    public IoProcessor<NioSession> getProcessor() {
        return this.processor;
    }

    SelectionKey getSelectionKey() {
        return this.key;
    }

    @Override // org.apache.mina.core.session.AbstractIoSession, org.apache.mina.core.session.IoSession
    public final boolean isActive() {
        return this.key.isValid();
    }

    void setSelectionKey(SelectionKey selectionKey) {
        this.key = selectionKey;
    }
}
