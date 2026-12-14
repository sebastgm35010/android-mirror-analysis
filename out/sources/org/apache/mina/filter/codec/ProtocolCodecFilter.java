package org.apache.mina.filter.codec;

import i6.a;
import i6.b;
import java.net.SocketAddress;
import java.util.Queue;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.FileRegion;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.apache.mina.core.future.DefaultWriteFuture;
import org.apache.mina.core.future.WriteFuture;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.DefaultWriteRequest;
import org.apache.mina.core.write.NothingWrittenException;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestWrapper;

/* JADX INFO: loaded from: classes8.dex */
public class ProtocolCodecFilter extends IoFilterAdapter {
    private final ProtocolCodecFactory factory;
    private static final a LOGGER = b.i(ProtocolCodecFilter.class);
    private static final Class<?>[] EMPTY_PARAMS = new Class[0];
    private static final IoBuffer EMPTY_BUFFER = IoBuffer.wrap(new byte[0]);
    private static final AttributeKey ENCODER = new AttributeKey(ProtocolCodecFilter.class, "encoder");
    private static final AttributeKey DECODER = new AttributeKey(ProtocolCodecFilter.class, "decoder");
    private static final AttributeKey DECODER_OUT = new AttributeKey(ProtocolCodecFilter.class, "decoderOut");
    private static final AttributeKey ENCODER_OUT = new AttributeKey(ProtocolCodecFilter.class, "encoderOut");

    private static class EncodedWriteRequest extends DefaultWriteRequest {
        public EncodedWriteRequest(Object obj, WriteFuture writeFuture, SocketAddress socketAddress) {
            super(obj, writeFuture, socketAddress);
        }

        @Override // org.apache.mina.core.write.DefaultWriteRequest, org.apache.mina.core.write.WriteRequest
        public boolean isEncoded() {
            return true;
        }
    }

    private static class MessageWriteRequest extends WriteRequestWrapper {
        public MessageWriteRequest(WriteRequest writeRequest) {
            super(writeRequest);
        }

        @Override // org.apache.mina.core.write.WriteRequestWrapper, org.apache.mina.core.write.WriteRequest
        public Object getMessage() {
            return ProtocolCodecFilter.EMPTY_BUFFER;
        }

        @Override // org.apache.mina.core.write.WriteRequestWrapper
        public String toString() {
            return "MessageWriteRequest, parent : " + super.toString();
        }
    }

    private static class ProtocolDecoderOutputImpl extends AbstractProtocolDecoderOutput {
        @Override // org.apache.mina.filter.codec.ProtocolDecoderOutput
        public void flush(IoFilter.NextFilter nextFilter, IoSession ioSession) {
            Queue<Object> messageQueue = getMessageQueue();
            while (!messageQueue.isEmpty()) {
                nextFilter.messageReceived(ioSession, messageQueue.poll());
            }
        }
    }

    private static class ProtocolEncoderOutputImpl extends AbstractProtocolEncoderOutput {
        private final SocketAddress destination;
        private final IoFilter.NextFilter nextFilter;
        private final IoSession session;

        public ProtocolEncoderOutputImpl(IoSession ioSession, IoFilter.NextFilter nextFilter, WriteRequest writeRequest) {
            this.session = ioSession;
            this.nextFilter = nextFilter;
            this.destination = writeRequest.getDestination();
        }

        @Override // org.apache.mina.filter.codec.ProtocolEncoderOutput
        public WriteFuture flush() {
            Object objPoll;
            Queue<Object> messageQueue = getMessageQueue();
            DefaultWriteFuture defaultWriteFuture = null;
            while (!messageQueue.isEmpty() && (objPoll = messageQueue.poll()) != null) {
                if (!(objPoll instanceof IoBuffer) || ((IoBuffer) objPoll).hasRemaining()) {
                    defaultWriteFuture = new DefaultWriteFuture(this.session);
                    this.nextFilter.filterWrite(this.session, new EncodedWriteRequest(objPoll, defaultWriteFuture, this.destination));
                }
            }
            return defaultWriteFuture == null ? DefaultWriteFuture.newNotWrittenFuture(this.session, new NothingWrittenException(AbstractIoSession.MESSAGE_SENT_REQUEST)) : defaultWriteFuture;
        }
    }

    public ProtocolCodecFilter(ProtocolCodecFactory protocolCodecFactory) {
        if (protocolCodecFactory == null) {
            throw new IllegalArgumentException("factory");
        }
        this.factory = protocolCodecFactory;
    }

    private void disposeCodec(IoSession ioSession) {
        disposeEncoder(ioSession);
        disposeDecoder(ioSession);
        disposeDecoderOut(ioSession);
    }

    private void disposeDecoder(IoSession ioSession) {
        ProtocolDecoder protocolDecoder = (ProtocolDecoder) ioSession.removeAttribute(DECODER);
        if (protocolDecoder == null) {
            return;
        }
        try {
            protocolDecoder.dispose(ioSession);
        } catch (Exception unused) {
            LOGGER.w("Failed to dispose: " + protocolDecoder.getClass().getName() + " (" + protocolDecoder + ')');
        }
    }

    private void disposeDecoderOut(IoSession ioSession) {
        ioSession.removeAttribute(DECODER_OUT);
    }

    private void disposeEncoder(IoSession ioSession) {
        ProtocolEncoder protocolEncoder = (ProtocolEncoder) ioSession.removeAttribute(ENCODER);
        if (protocolEncoder == null) {
            return;
        }
        try {
            protocolEncoder.dispose(ioSession);
        } catch (Exception unused) {
            LOGGER.w("Failed to dispose: " + protocolEncoder.getClass().getName() + " (" + protocolEncoder + ')');
        }
    }

    private ProtocolDecoderOutput getDecoderOut(IoSession ioSession, IoFilter.NextFilter nextFilter) {
        Object obj = DECODER_OUT;
        ProtocolDecoderOutput protocolDecoderOutput = (ProtocolDecoderOutput) ioSession.getAttribute(obj);
        if (protocolDecoderOutput != null) {
            return protocolDecoderOutput;
        }
        ProtocolDecoderOutputImpl protocolDecoderOutputImpl = new ProtocolDecoderOutputImpl();
        ioSession.setAttribute(obj, protocolDecoderOutputImpl);
        return protocolDecoderOutputImpl;
    }

    private ProtocolEncoderOutput getEncoderOut(IoSession ioSession, IoFilter.NextFilter nextFilter, WriteRequest writeRequest) {
        Object obj = ENCODER_OUT;
        ProtocolEncoderOutput protocolEncoderOutput = (ProtocolEncoderOutput) ioSession.getAttribute(obj);
        if (protocolEncoderOutput != null) {
            return protocolEncoderOutput;
        }
        ProtocolEncoderOutputImpl protocolEncoderOutputImpl = new ProtocolEncoderOutputImpl(ioSession, nextFilter, writeRequest);
        ioSession.setAttribute(obj, protocolEncoderOutputImpl);
        return protocolEncoderOutputImpl;
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void filterWrite(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws Exception {
        Object objPoll;
        Object message = writeRequest.getMessage();
        if ((message instanceof IoBuffer) || (message instanceof FileRegion)) {
            nextFilter.filterWrite(ioSession, writeRequest);
            return;
        }
        ProtocolEncoder encoder = this.factory.getEncoder(ioSession);
        ProtocolEncoderOutput encoderOut = getEncoderOut(ioSession, nextFilter, writeRequest);
        if (encoder == null) {
            throw new ProtocolEncoderException("The encoder is null for the session " + ioSession);
        }
        try {
            encoder.encode(ioSession, message, encoderOut);
            Queue<Object> messageQueue = ((AbstractProtocolEncoderOutput) encoderOut).getMessageQueue();
            while (!messageQueue.isEmpty() && (objPoll = messageQueue.poll()) != null) {
                if (!(objPoll instanceof IoBuffer) || ((IoBuffer) objPoll).hasRemaining()) {
                    nextFilter.filterWrite(ioSession, new EncodedWriteRequest(objPoll, null, writeRequest.getDestination()));
                }
            }
            nextFilter.filterWrite(ioSession, new MessageWriteRequest(writeRequest));
        } catch (Exception e7) {
            if (!(e7 instanceof ProtocolEncoderException)) {
                throw new ProtocolEncoderException(e7);
            }
        }
    }

    public ProtocolEncoder getEncoder(IoSession ioSession) {
        return (ProtocolEncoder) ioSession.getAttribute(ENCODER);
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void messageReceived(IoFilter.NextFilter nextFilter, IoSession ioSession, Object obj) throws Exception {
        LOGGER.l("Processing a MESSAGE_RECEIVED for session {}", Long.valueOf(ioSession.getId()));
        if (!(obj instanceof IoBuffer)) {
            nextFilter.messageReceived(ioSession, obj);
            return;
        }
        IoBuffer ioBuffer = (IoBuffer) obj;
        ProtocolDecoder decoder = this.factory.getDecoder(ioSession);
        ProtocolDecoderOutput decoderOut = getDecoderOut(ioSession, nextFilter);
        while (ioBuffer.hasRemaining()) {
            int iPosition = ioBuffer.position();
            try {
                synchronized (ioSession) {
                    try {
                        decoder.decode(ioSession, ioBuffer, decoderOut);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                decoderOut.flush(nextFilter, ioSession);
            } catch (Exception e7) {
                ProtocolDecoderException protocolDecoderException = e7 instanceof ProtocolDecoderException ? (ProtocolDecoderException) e7 : new ProtocolDecoderException(e7);
                if (protocolDecoderException.getHexdump() == null) {
                    int iPosition2 = ioBuffer.position();
                    ioBuffer.position(iPosition);
                    protocolDecoderException.setHexdump(ioBuffer.getHexDump());
                    ioBuffer.position(iPosition2);
                }
                decoderOut.flush(nextFilter, ioSession);
                nextFilter.exceptionCaught(ioSession, protocolDecoderException);
                if (!(e7 instanceof RecoverableProtocolDecoderException) || ioBuffer.position() == iPosition) {
                    return;
                }
            }
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void messageSent(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws Exception {
        if (writeRequest instanceof EncodedWriteRequest) {
            return;
        }
        if (writeRequest instanceof MessageWriteRequest) {
            nextFilter.messageSent(ioSession, ((MessageWriteRequest) writeRequest).getParentRequest());
        } else {
            nextFilter.messageSent(ioSession, writeRequest);
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void onPostRemove(IoFilterChain ioFilterChain, String str, IoFilter.NextFilter nextFilter) throws Exception {
        disposeCodec(ioFilterChain.getSession());
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void onPreAdd(IoFilterChain ioFilterChain, String str, IoFilter.NextFilter nextFilter) throws Exception {
        if (ioFilterChain.contains(this)) {
            throw new IllegalArgumentException("You can't add the same filter instance more than once.  Create another instance and add it.");
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void sessionClosed(IoFilter.NextFilter nextFilter, IoSession ioSession) throws Exception {
        ProtocolDecoder decoder = this.factory.getDecoder(ioSession);
        ProtocolDecoderOutput decoderOut = getDecoderOut(ioSession, nextFilter);
        try {
            try {
                decoder.finishDecode(ioSession, decoderOut);
                disposeCodec(ioSession);
                decoderOut.flush(nextFilter, ioSession);
                nextFilter.sessionClosed(ioSession);
            } catch (Exception e7) {
                if (e7 instanceof ProtocolDecoderException) {
                    throw ((ProtocolDecoderException) e7);
                }
                throw new ProtocolDecoderException(e7);
            }
        } catch (Throwable th) {
            disposeCodec(ioSession);
            decoderOut.flush(nextFilter, ioSession);
            throw th;
        }
    }

    public ProtocolCodecFilter(final ProtocolEncoder protocolEncoder, final ProtocolDecoder protocolDecoder) {
        if (protocolEncoder == null) {
            throw new IllegalArgumentException("encoder");
        }
        if (protocolDecoder != null) {
            this.factory = new ProtocolCodecFactory() { // from class: org.apache.mina.filter.codec.ProtocolCodecFilter.1
                @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
                public ProtocolDecoder getDecoder(IoSession ioSession) {
                    return protocolDecoder;
                }

                @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
                public ProtocolEncoder getEncoder(IoSession ioSession) {
                    return protocolEncoder;
                }
            };
            return;
        }
        throw new IllegalArgumentException("decoder");
    }

    public ProtocolCodecFilter(Class<? extends ProtocolEncoder> cls, Class<? extends ProtocolDecoder> cls2) {
        if (cls == null) {
            throw new IllegalArgumentException("encoderClass");
        }
        if (cls2 != null) {
            if (ProtocolEncoder.class.isAssignableFrom(cls)) {
                if (ProtocolDecoder.class.isAssignableFrom(cls2)) {
                    try {
                        Class<?>[] clsArr = EMPTY_PARAMS;
                        cls.getConstructor(clsArr);
                        try {
                            cls2.getConstructor(clsArr);
                            try {
                                final ProtocolEncoder protocolEncoderNewInstance = cls.newInstance();
                                try {
                                    final ProtocolDecoder protocolDecoderNewInstance = cls2.newInstance();
                                    this.factory = new ProtocolCodecFactory() { // from class: org.apache.mina.filter.codec.ProtocolCodecFilter.2
                                        @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
                                        public ProtocolDecoder getDecoder(IoSession ioSession) throws Exception {
                                            return protocolDecoderNewInstance;
                                        }

                                        @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
                                        public ProtocolEncoder getEncoder(IoSession ioSession) throws Exception {
                                            return protocolEncoderNewInstance;
                                        }
                                    };
                                    return;
                                } catch (Exception unused) {
                                    throw new IllegalArgumentException("decoderClass cannot be initialized");
                                }
                            } catch (Exception unused2) {
                                throw new IllegalArgumentException("encoderClass cannot be initialized");
                            }
                        } catch (NoSuchMethodException unused3) {
                            throw new IllegalArgumentException("decoderClass doesn't have a public default constructor.");
                        }
                    } catch (NoSuchMethodException unused4) {
                        throw new IllegalArgumentException("encoderClass doesn't have a public default constructor.");
                    }
                }
                throw new IllegalArgumentException("decoderClass: " + cls2.getName());
            }
            throw new IllegalArgumentException("encoderClass: " + cls.getName());
        }
        throw new IllegalArgumentException("decoderClass");
    }
}
