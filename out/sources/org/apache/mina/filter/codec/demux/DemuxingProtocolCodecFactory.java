package org.apache.mina.filter.codec.demux;

import java.util.Iterator;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolCodecFactory;
import org.apache.mina.filter.codec.ProtocolDecoder;
import org.apache.mina.filter.codec.ProtocolEncoder;

/* JADX INFO: loaded from: classes8.dex */
public class DemuxingProtocolCodecFactory implements ProtocolCodecFactory {
    private final DemuxingProtocolEncoder encoder = new DemuxingProtocolEncoder();
    private final DemuxingProtocolDecoder decoder = new DemuxingProtocolDecoder();

    public void addMessageDecoder(Class<? extends MessageDecoder> cls) {
        this.decoder.addMessageDecoder(cls);
    }

    public void addMessageEncoder(Class<?> cls, Class<? extends MessageEncoder> cls2) {
        this.encoder.addMessageEncoder(cls, cls2);
    }

    @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
    public ProtocolDecoder getDecoder(IoSession ioSession) throws Exception {
        return this.decoder;
    }

    @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
    public ProtocolEncoder getEncoder(IoSession ioSession) throws Exception {
        return this.encoder;
    }

    public void addMessageDecoder(MessageDecoder messageDecoder) {
        this.decoder.addMessageDecoder(messageDecoder);
    }

    public <T> void addMessageEncoder(Class<T> cls, MessageEncoder<? super T> messageEncoder) {
        this.encoder.addMessageEncoder(cls, messageEncoder);
    }

    public void addMessageDecoder(MessageDecoderFactory messageDecoderFactory) {
        this.decoder.addMessageDecoder(messageDecoderFactory);
    }

    public <T> void addMessageEncoder(Class<T> cls, MessageEncoderFactory<? super T> messageEncoderFactory) {
        this.encoder.addMessageEncoder(cls, messageEncoderFactory);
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
