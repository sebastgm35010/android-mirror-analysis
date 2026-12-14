package org.apache.mina.filter.codec;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CumulativeProtocolDecoder extends ProtocolDecoderAdapter {
    private final AttributeKey BUFFER = new AttributeKey(getClass(), "buffer");
    private boolean transportMetadataFragmentation = true;

    protected CumulativeProtocolDecoder() {
    }

    private void removeSessionBuffer(IoSession ioSession) {
        ioSession.removeAttribute(this.BUFFER);
    }

    private void storeRemainingInSession(IoBuffer ioBuffer, IoSession ioSession) {
        IoBuffer autoExpand = IoBuffer.allocate(ioBuffer.capacity()).setAutoExpand(true);
        autoExpand.order(ioBuffer.order());
        autoExpand.put(ioBuffer);
        ioSession.setAttribute(this.BUFFER, autoExpand);
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoder
    public void decode(IoSession ioSession, IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        boolean z6;
        if (this.transportMetadataFragmentation && !ioSession.getTransportMetadata().hasFragmentation()) {
            while (ioBuffer.hasRemaining() && doDecode(ioSession, ioBuffer, protocolDecoderOutput)) {
            }
            return;
        }
        IoBuffer ioBuffer2 = (IoBuffer) ioSession.getAttribute(this.BUFFER);
        if (ioBuffer2 != null) {
            z6 = true;
            if (ioBuffer2.isAutoExpand()) {
                try {
                    ioBuffer2.put(ioBuffer);
                    ioBuffer2.flip();
                    ioBuffer = ioBuffer2;
                } catch (IllegalStateException | IndexOutOfBoundsException unused) {
                    ioBuffer2.flip();
                    IoBuffer autoExpand = IoBuffer.allocate(ioBuffer2.remaining() + ioBuffer.remaining()).setAutoExpand(true);
                    autoExpand.order(ioBuffer2.order());
                    autoExpand.put(ioBuffer2);
                    autoExpand.put(ioBuffer);
                    autoExpand.flip();
                    ioSession.setAttribute(this.BUFFER, autoExpand);
                    ioBuffer = autoExpand;
                }
            } else {
                ioBuffer2.flip();
                IoBuffer autoExpand2 = IoBuffer.allocate(ioBuffer2.remaining() + ioBuffer.remaining()).setAutoExpand(true);
                autoExpand2.order(ioBuffer2.order());
                autoExpand2.put(ioBuffer2);
                autoExpand2.put(ioBuffer);
                autoExpand2.flip();
                ioSession.setAttribute(this.BUFFER, autoExpand2);
                ioBuffer = autoExpand2;
            }
        } else {
            z6 = false;
        }
        do {
            int iPosition = ioBuffer.position();
            if (!doDecode(ioSession, ioBuffer, protocolDecoderOutput)) {
                break;
            } else if (ioBuffer.position() == iPosition) {
                throw new IllegalStateException("doDecode() can't return true when buffer is not consumed.");
            }
        } while (ioBuffer.hasRemaining());
        if (!ioBuffer.hasRemaining()) {
            if (z6) {
                removeSessionBuffer(ioSession);
            }
        } else if (z6 && ioBuffer.isAutoExpand()) {
            ioBuffer.compact();
        } else {
            storeRemainingInSession(ioBuffer, ioSession);
        }
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoderAdapter, org.apache.mina.filter.codec.ProtocolDecoder
    public void dispose(IoSession ioSession) throws Exception {
        removeSessionBuffer(ioSession);
    }

    protected abstract boolean doDecode(IoSession ioSession, IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    public void setTransportMetadataFragmentation(boolean z6) {
        this.transportMetadataFragmentation = z6;
    }
}
