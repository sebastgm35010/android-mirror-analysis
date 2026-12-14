package org.apache.mina.filter.codec.demux;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.CumulativeProtocolDecoder;
import org.apache.mina.filter.codec.ProtocolDecoderException;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public class DemuxingProtocolDecoder extends CumulativeProtocolDecoder {
    private static final Class<?>[] EMPTY_PARAMS = new Class[0];
    private final AttributeKey STATE = new AttributeKey(getClass(), "state");
    private MessageDecoderFactory[] decoderFactories = new MessageDecoderFactory[0];

    private static class DefaultConstructorMessageDecoderFactory implements MessageDecoderFactory {
        private final Class<?> decoderClass;

        @Override // org.apache.mina.filter.codec.demux.MessageDecoderFactory
        public MessageDecoder getDecoder() throws Exception {
            return (MessageDecoder) this.decoderClass.newInstance();
        }

        private DefaultConstructorMessageDecoderFactory(Class<?> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("decoderClass");
            }
            if (!MessageDecoder.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("decoderClass is not assignable to MessageDecoder");
            }
            this.decoderClass = cls;
        }
    }

    private static class SingletonMessageDecoderFactory implements MessageDecoderFactory {
        private final MessageDecoder decoder;

        @Override // org.apache.mina.filter.codec.demux.MessageDecoderFactory
        public MessageDecoder getDecoder() {
            return this.decoder;
        }

        private SingletonMessageDecoderFactory(MessageDecoder messageDecoder) {
            if (messageDecoder == null) {
                throw new IllegalArgumentException("decoder");
            }
            this.decoder = messageDecoder;
        }
    }

    private class State {
        private MessageDecoder currentDecoder;
        private final MessageDecoder[] decoders;

        private State() throws Exception {
            MessageDecoderFactory[] messageDecoderFactoryArr = DemuxingProtocolDecoder.this.decoderFactories;
            this.decoders = new MessageDecoder[messageDecoderFactoryArr.length];
            for (int length = messageDecoderFactoryArr.length - 1; length >= 0; length--) {
                this.decoders[length] = messageDecoderFactoryArr[length].getDecoder();
            }
        }
    }

    private State getState(IoSession ioSession) throws Exception {
        State state = (State) ioSession.getAttribute(this.STATE);
        if (state != null) {
            return state;
        }
        State state2 = new State();
        State state3 = (State) ioSession.setAttributeIfAbsent(this.STATE, state2);
        return state3 != null ? state3 : state2;
    }

    public void addMessageDecoder(Class<? extends MessageDecoder> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("decoderClass");
        }
        try {
            cls.getConstructor(EMPTY_PARAMS);
            if (MessageDecoder.class.isAssignableFrom(cls)) {
                addMessageDecoder(new DefaultConstructorMessageDecoderFactory(cls));
                return;
            }
            throw new IllegalArgumentException("Unregisterable type: " + cls);
        } catch (NoSuchMethodException unused) {
            throw new IllegalArgumentException("The specified class doesn't have a public default constructor.");
        }
    }

    @Override // org.apache.mina.filter.codec.CumulativeProtocolDecoder, org.apache.mina.filter.codec.ProtocolDecoderAdapter, org.apache.mina.filter.codec.ProtocolDecoder
    public void dispose(IoSession ioSession) throws Exception {
        super.dispose(ioSession);
        ioSession.removeAttribute(this.STATE);
    }

    @Override // org.apache.mina.filter.codec.CumulativeProtocolDecoder
    protected boolean doDecode(IoSession ioSession, IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        State state = getState(ioSession);
        if (state.currentDecoder == null) {
            MessageDecoder[] messageDecoderArr = state.decoders;
            int i7 = 0;
            for (int length = messageDecoderArr.length - 1; length >= 0; length--) {
                MessageDecoder messageDecoder = messageDecoderArr[length];
                int iLimit = ioBuffer.limit();
                int iPosition = ioBuffer.position();
                try {
                    MessageDecoderResult messageDecoderResultDecodable = messageDecoder.decodable(ioSession, ioBuffer);
                    ioBuffer.position(iPosition);
                    ioBuffer.limit(iLimit);
                    if (messageDecoderResultDecodable == MessageDecoder.OK) {
                        state.currentDecoder = messageDecoder;
                        break;
                    }
                    if (messageDecoderResultDecodable == MessageDecoder.NOT_OK) {
                        i7++;
                    } else if (messageDecoderResultDecodable != MessageDecoder.NEED_DATA) {
                        throw new IllegalStateException("Unexpected decode result (see your decodable()): " + messageDecoderResultDecodable);
                    }
                } catch (Throwable th) {
                    ioBuffer.position(iPosition);
                    ioBuffer.limit(iLimit);
                    throw th;
                }
            }
            if (i7 == messageDecoderArr.length) {
                String hexDump = ioBuffer.getHexDump();
                ioBuffer.position(ioBuffer.limit());
                ProtocolDecoderException protocolDecoderException = new ProtocolDecoderException("No appropriate message decoder: " + hexDump);
                protocolDecoderException.setHexdump(hexDump);
                throw protocolDecoderException;
            }
            if (state.currentDecoder == null) {
                return false;
            }
        }
        try {
            MessageDecoderResult messageDecoderResultDecode = state.currentDecoder.decode(ioSession, ioBuffer, protocolDecoderOutput);
            if (messageDecoderResultDecode == MessageDecoder.OK) {
                state.currentDecoder = null;
                return true;
            }
            if (messageDecoderResultDecode == MessageDecoder.NEED_DATA) {
                return false;
            }
            if (messageDecoderResultDecode == MessageDecoder.NOT_OK) {
                state.currentDecoder = null;
                throw new ProtocolDecoderException("Message decoder returned NOT_OK.");
            }
            state.currentDecoder = null;
            throw new IllegalStateException("Unexpected decode result (see your decode()): " + messageDecoderResultDecode);
        } catch (Exception e7) {
            state.currentDecoder = null;
            throw e7;
        }
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoderAdapter, org.apache.mina.filter.codec.ProtocolDecoder
    public void finishDecode(IoSession ioSession, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        super.finishDecode(ioSession, protocolDecoderOutput);
        MessageDecoder messageDecoder = getState(ioSession).currentDecoder;
        if (messageDecoder == null) {
            return;
        }
        messageDecoder.finishDecode(ioSession, protocolDecoderOutput);
    }

    public void addMessageDecoder(MessageDecoder messageDecoder) {
        addMessageDecoder(new SingletonMessageDecoderFactory(messageDecoder));
    }

    public void addMessageDecoder(MessageDecoderFactory messageDecoderFactory) {
        if (messageDecoderFactory != null) {
            MessageDecoderFactory[] messageDecoderFactoryArr = this.decoderFactories;
            MessageDecoderFactory[] messageDecoderFactoryArr2 = new MessageDecoderFactory[messageDecoderFactoryArr.length + 1];
            System.arraycopy(messageDecoderFactoryArr, 0, messageDecoderFactoryArr2, 0, messageDecoderFactoryArr.length);
            messageDecoderFactoryArr2[messageDecoderFactoryArr.length] = messageDecoderFactory;
            this.decoderFactories = messageDecoderFactoryArr2;
            return;
        }
        throw new IllegalArgumentException("factory");
    }
}
