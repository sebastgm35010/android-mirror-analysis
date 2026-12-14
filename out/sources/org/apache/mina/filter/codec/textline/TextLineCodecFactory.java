package org.apache.mina.filter.codec.textline;

import java.nio.charset.Charset;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolCodecFactory;
import org.apache.mina.filter.codec.ProtocolDecoder;
import org.apache.mina.filter.codec.ProtocolEncoder;

/* JADX INFO: loaded from: classes8.dex */
public class TextLineCodecFactory implements ProtocolCodecFactory {
    private final TextLineDecoder decoder;
    private final TextLineEncoder encoder;

    public TextLineCodecFactory() {
        this(Charset.defaultCharset());
    }

    @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
    public ProtocolDecoder getDecoder(IoSession ioSession) {
        return this.decoder;
    }

    public int getDecoderMaxLineLength() {
        return this.decoder.getMaxLineLength();
    }

    @Override // org.apache.mina.filter.codec.ProtocolCodecFactory
    public ProtocolEncoder getEncoder(IoSession ioSession) {
        return this.encoder;
    }

    public int getEncoderMaxLineLength() {
        return this.encoder.getMaxLineLength();
    }

    public void setDecoderMaxLineLength(int i7) {
        this.decoder.setMaxLineLength(i7);
    }

    public void setEncoderMaxLineLength(int i7) {
        this.encoder.setMaxLineLength(i7);
    }

    public TextLineCodecFactory(Charset charset) {
        this.encoder = new TextLineEncoder(charset, LineDelimiter.UNIX);
        this.decoder = new TextLineDecoder(charset, LineDelimiter.AUTO);
    }

    public TextLineCodecFactory(Charset charset, String str, String str2) {
        this.encoder = new TextLineEncoder(charset, str);
        this.decoder = new TextLineDecoder(charset, str2);
    }

    public TextLineCodecFactory(Charset charset, LineDelimiter lineDelimiter, LineDelimiter lineDelimiter2) {
        this.encoder = new TextLineEncoder(charset, lineDelimiter);
        this.decoder = new TextLineDecoder(charset, lineDelimiter2);
    }
}
