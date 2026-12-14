package org.apache.mina.filter.codec.prefixedstring;

import java.nio.charset.Charset;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolEncoderAdapter;
import org.apache.mina.filter.codec.ProtocolEncoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public class PrefixedStringEncoder extends ProtocolEncoderAdapter {
    public static final int DEFAULT_MAX_DATA_LENGTH = 2048;
    public static final int DEFAULT_PREFIX_LENGTH = 4;
    private final Charset charset;
    private int maxDataLength;
    private int prefixLength;

    public PrefixedStringEncoder(Charset charset, int i7, int i8) {
        this.charset = charset;
        this.prefixLength = i7;
        this.maxDataLength = i8;
    }

    @Override // org.apache.mina.filter.codec.ProtocolEncoder
    public void encode(IoSession ioSession, Object obj, ProtocolEncoderOutput protocolEncoderOutput) throws Exception {
        String str = (String) obj;
        IoBuffer autoExpand = IoBuffer.allocate(str.length()).setAutoExpand(true);
        autoExpand.putPrefixedString(str, this.prefixLength, this.charset.newEncoder());
        if (autoExpand.position() <= this.maxDataLength) {
            autoExpand.flip();
            protocolEncoderOutput.write(autoExpand);
        } else {
            throw new IllegalArgumentException("Data length: " + autoExpand.position());
        }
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
        if (i7 == 1 || i7 == 2 || i7 == 4) {
            this.prefixLength = i7;
            return;
        }
        throw new IllegalArgumentException("prefixLength: " + i7);
    }

    public PrefixedStringEncoder(Charset charset, int i7) {
        this(charset, i7, 2048);
    }

    public PrefixedStringEncoder(Charset charset) {
        this(charset, 4);
    }

    public PrefixedStringEncoder() {
        this(Charset.defaultCharset());
    }
}
