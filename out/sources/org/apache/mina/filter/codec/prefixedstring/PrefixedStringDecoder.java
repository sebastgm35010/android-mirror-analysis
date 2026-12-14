package org.apache.mina.filter.codec.prefixedstring;

import java.nio.charset.Charset;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.CumulativeProtocolDecoder;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public class PrefixedStringDecoder extends CumulativeProtocolDecoder {
    public static final int DEFAULT_MAX_DATA_LENGTH = 2048;
    public static final int DEFAULT_PREFIX_LENGTH = 4;
    private final Charset charset;
    private int maxDataLength;
    private int prefixLength;

    public PrefixedStringDecoder(Charset charset, int i7, int i8) {
        this.charset = charset;
        this.prefixLength = i7;
        this.maxDataLength = i8;
    }

    @Override // org.apache.mina.filter.codec.CumulativeProtocolDecoder
    protected boolean doDecode(IoSession ioSession, IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        if (!ioBuffer.prefixedDataAvailable(this.prefixLength, this.maxDataLength)) {
            return false;
        }
        protocolDecoderOutput.write(ioBuffer.getPrefixedString(this.prefixLength, this.charset.newDecoder()));
        return true;
    }

    public int getMaxDataLength() {
        return this.maxDataLength;
    }

    public int getPrefixLength() {
        return this.prefixLength;
    }

    public void setMaxDataLength(int i7) {
        this.maxDataLength = i7;
    }

    public void setPrefixLength(int i7) {
        this.prefixLength = i7;
    }

    public PrefixedStringDecoder(Charset charset, int i7) {
        this(charset, i7, 2048);
    }

    public PrefixedStringDecoder(Charset charset) {
        this(charset, 4);
    }
}
