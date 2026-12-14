package org.apache.mina.filter.codec.demux;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.UnknownMessageTypeException;
import org.apache.mina.filter.codec.ProtocolEncoder;
import org.apache.mina.filter.codec.ProtocolEncoderOutput;
import org.apache.mina.util.CopyOnWriteMap;
import org.apache.mina.util.IdentityHashSet;

/* JADX INFO: loaded from: classes8.dex */
public class DemuxingProtocolEncoder implements ProtocolEncoder {
    private static final Class<?>[] EMPTY_PARAMS = new Class[0];
    private final AttributeKey STATE = new AttributeKey(getClass(), "state");
    private final Map<Class<?>, MessageEncoderFactory> type2encoderFactory = new CopyOnWriteMap();

    private static class DefaultConstructorMessageEncoderFactory<T> implements MessageEncoderFactory<T> {
        private final Class<MessageEncoder<T>> encoderClass;

        @Override // org.apache.mina.filter.codec.demux.MessageEncoderFactory
        public MessageEncoder<T> getEncoder() throws Exception {
            return this.encoderClass.newInstance();
        }

        private DefaultConstructorMessageEncoderFactory(Class<MessageEncoder<T>> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("encoderClass");
            }
            if (!MessageEncoder.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("encoderClass is not assignable to MessageEncoder");
            }
            this.encoderClass = cls;
        }
    }

    private static class SingletonMessageEncoderFactory<T> implements MessageEncoderFactory<T> {
        private final MessageEncoder<T> encoder;

        @Override // org.apache.mina.filter.codec.demux.MessageEncoderFactory
        public MessageEncoder<T> getEncoder() {
            return this.encoder;
        }

        private SingletonMessageEncoderFactory(MessageEncoder<T> messageEncoder) {
            if (messageEncoder == null) {
                throw new IllegalArgumentException("encoder");
            }
            this.encoder = messageEncoder;
        }
    }

    private class State {
        private final ConcurrentHashMap<Class<?>, MessageEncoder> findEncoderCache;
        private final Map<Class<?>, MessageEncoder> type2encoder;

        private State() throws Exception {
            this.findEncoderCache = new ConcurrentHashMap<>();
            this.type2encoder = new ConcurrentHashMap();
            for (Map.Entry entry : DemuxingProtocolEncoder.this.type2encoderFactory.entrySet()) {
                this.type2encoder.put((Class<?>) entry.getKey(), ((MessageEncoderFactory) entry.getValue()).getEncoder());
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

    public void addMessageEncoder(Class<?> cls, Class<? extends MessageEncoder> cls2) {
        if (cls2 == null) {
            throw new IllegalArgumentException("encoderClass");
        }
        try {
            cls2.getConstructor(EMPTY_PARAMS);
            if (MessageEncoder.class.isAssignableFrom(cls2)) {
                addMessageEncoder(cls, new DefaultConstructorMessageEncoderFactory(cls2));
                return;
            }
            throw new IllegalArgumentException("Unregisterable type: " + cls2);
        } catch (NoSuchMethodException unused) {
            throw new IllegalArgumentException("The specified class doesn't have a public default constructor.");
        }
    }

    @Override // org.apache.mina.filter.codec.ProtocolEncoder
    public void dispose(IoSession ioSession) throws Exception {
        ioSession.removeAttribute(this.STATE);
    }

    @Override // org.apache.mina.filter.codec.ProtocolEncoder
    public void encode(IoSession ioSession, Object obj, ProtocolEncoderOutput protocolEncoderOutput) throws Exception {
        MessageEncoder<Object> messageEncoderFindEncoder = findEncoder(getState(ioSession), obj.getClass());
        if (messageEncoderFindEncoder != null) {
            messageEncoderFindEncoder.encode(ioSession, obj, protocolEncoderOutput);
            return;
        }
        throw new UnknownMessageTypeException("No message encoder found for message: " + obj);
    }

    protected MessageEncoder<Object> findEncoder(State state, Class<?> cls) {
        return findEncoder(state, cls, null);
    }

    private MessageEncoder<Object> findEncoder(State state, Class<?> cls, Set<Class<?>> set) {
        Class<? super Object> superclass;
        if (set != null && set.contains(cls)) {
            return null;
        }
        MessageEncoder<Object> messageEncoder = (MessageEncoder) state.findEncoderCache.get(cls);
        if (messageEncoder != null) {
            return messageEncoder;
        }
        MessageEncoder<Object> messageEncoderFindEncoder = (MessageEncoder) state.type2encoder.get(cls);
        if (messageEncoderFindEncoder == null) {
            if (set == null) {
                set = new IdentityHashSet<>();
            }
            set.add(cls);
            for (Class<?> cls2 : cls.getInterfaces()) {
                messageEncoderFindEncoder = findEncoder(state, cls2, set);
                if (messageEncoderFindEncoder != null) {
                    break;
                }
            }
        }
        if (messageEncoderFindEncoder == null && (superclass = cls.getSuperclass()) != null) {
            messageEncoderFindEncoder = findEncoder(state, superclass);
        }
        if (messageEncoderFindEncoder == null) {
            return messageEncoderFindEncoder;
        }
        state.findEncoderCache.put(cls, messageEncoderFindEncoder);
        MessageEncoder<Object> messageEncoder2 = (MessageEncoder) state.findEncoderCache.putIfAbsent(cls, messageEncoderFindEncoder);
        return messageEncoder2 != null ? messageEncoder2 : messageEncoderFindEncoder;
    }

    public <T> void addMessageEncoder(Class<T> cls, MessageEncoder<? super T> messageEncoder) {
        addMessageEncoder(cls, new SingletonMessageEncoderFactory(messageEncoder));
    }

    public <T> void addMessageEncoder(Class<T> cls, MessageEncoderFactory<? super T> messageEncoderFactory) {
        if (cls == null) {
            throw new IllegalArgumentException("messageType");
        }
        if (messageEncoderFactory != null) {
            synchronized (this.type2encoderFactory) {
                try {
                    if (!this.type2encoderFactory.containsKey(cls)) {
                        this.type2encoderFactory.put(cls, messageEncoderFactory);
                    } else {
                        throw new IllegalStateException("The specified message type (" + cls.getName() + ") is registered already.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw new IllegalArgumentException("factory");
    }

    public void addMessageEncoder(Iterable<Class<?>> iterable, Class<? extends MessageEncoder> cls) {
        Iterator<Class<?>> it = iterable.iterator();
        while (it.hasNext()) {
            addMessageEncoder(it.next(), cls);
        }
    }

    public <T> void addMessageEncoder(Iterable<Class<? extends T>> iterable, MessageEncoder<? super T> messageEncoder) {
        Iterator<Class<? extends T>> it = iterable.iterator();
        while (it.hasNext()) {
            addMessageEncoder(it.next(), messageEncoder);
        }
    }

    public <T> void addMessageEncoder(Iterable<Class<? extends T>> iterable, MessageEncoderFactory<? super T> messageEncoderFactory) {
        Iterator<Class<? extends T>> it = iterable.iterator();
        while (it.hasNext()) {
            addMessageEncoder(it.next(), messageEncoderFactory);
        }
    }
}
