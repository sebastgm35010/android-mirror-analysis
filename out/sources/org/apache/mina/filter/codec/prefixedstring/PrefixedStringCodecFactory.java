package org.apache.mina.filter.codec.prefixedstring;

import java.nio.charset.Charset;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolCodecFactory;
import org.apache.mina.filter.codec.ProtocolDecoder;
import org.apache.mina.filter.codec.ProtocolEncoder;

/* JADX INFO: loaded from: classes8.dex */
public class PrefixedStringCodecFactory implements ProtocolCodecFactory {
    private final PrefixedStringDecoder decoder;
    private final PrefixedStringEncoder encoder;

    public PrefixedStringCodecFactory(Charset charset) {
        this.encoder = new PrefixedStringEncoder(charset);
        this.decoder = new PrefixedStringDecoder(charset);
    }

    @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
    public ProtocolDecoder getDecoder(IoSession ioSession) throws Exception {
        return this.decoder;
    }

    public int getDecoderMaxDataLength() {
        return this.decoder.getMaxDataLength();
    }

    public int getDecoderPrefixLength() {
        return this.decoder.getPrefixLength();
    }

    @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
    public ProtocolEncoder getEncoder(IoSession ioSession) throws Exception {
        return this.encoder;
    }

    public int getEncoderMaxDataLength() {
        return this.encoder.getMaxDataLength();
    }

    public int getEncoderPrefixLength() {
        return this.encoder.getPrefixLength();
    }

    public void setDecoderMaxDataLength(int i7) {
        this.decoder.setMaxDataLength(i7);
    }

    public void setDecoderPrefixLength(int i7) {
        this.decoder.setPrefixLength(i7);
    }

    public void setEncoderMaxDataLength(int i7) {
        this.encoder.setMaxDataLength(i7);
    }

    public void setEncoderPrefixLength(int i7) {
        this.encoder.setPrefixLength(i7);
    }

    public PrefixedStringCodecFactory() {
        this(Charset.defaultCharset());
    }
}
