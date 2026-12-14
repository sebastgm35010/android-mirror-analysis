package org.apache.mina.filter.codec.textline;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolEncoderAdapter;
import org.apache.mina.filter.codec.ProtocolEncoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public class TextLineEncoder extends ProtocolEncoderAdapter {
    private static final AttributeKey ENCODER = new AttributeKey(TextLineEncoder.class, "encoder");
    private final Charset charset;
    private final LineDelimiter delimiter;
    private int maxLineLength;

    public TextLineEncoder() {
        this(Charset.defaultCharset(), LineDelimiter.UNIX);
    }

    public void dispose() throws Exception {
    }

    @Override // org.apache.mina.filter.codec.ProtocolEncoder
    public void encode(IoSession ioSession, Object obj, ProtocolEncoderOutput protocolEncoderOutput) throws Exception {
        Object obj2 = ENCODER;
        CharsetEncoder charsetEncoderNewEncoder = (CharsetEncoder) ioSession.getAttribute(obj2);
        if (charsetEncoderNewEncoder == null) {
            charsetEncoderNewEncoder = this.charset.newEncoder();
            ioSession.setAttribute(obj2, charsetEncoderNewEncoder);
        }
        String string = obj == null ? "" : obj.toString();
        IoBuffer autoExpand = IoBuffer.allocate(string.length()).setAutoExpand(true);
        autoExpand.putString(string, charsetEncoderNewEncoder);
        if (autoExpand.position() <= this.maxLineLength) {
            autoExpand.putString(this.delimiter.getValue(), charsetEncoderNewEncoder);
            autoExpand.flip();
            protocolEncoderOutput.write(autoExpand);
        } else {
            throw new IllegalArgumentException("Line length: " + autoExpand.position());
        }
    }

    public int getMaxLineLength() {
        return this.maxLineLength;
    }

    public void setMaxLineLength(int i7) {
        if (i7 > 0) {
            this.maxLineLength = i7;
            return;
        }
        throw new IllegalArgumentException("maxLineLength: " + i7);
    }

    public TextLineEncoder(String str) {
        this(new LineDelimiter(str));
    }

    public TextLineEncoder(LineDelimiter lineDelimiter) {
        this(Charset.defaultCharset(), lineDelimiter);
    }

    public TextLineEncoder(Charset charset) {
        this(charset, LineDelimiter.UNIX);
    }

    public TextLineEncoder(Charset charset, String str) {
        this(charset, new LineDelimiter(str));
    }

    public TextLineEncoder(Charset charset, LineDelimiter lineDelimiter) {
        this.maxLineLength = Integer.MAX_VALUE;
        if (charset == null) {
            throw new IllegalArgumentException("charset");
        }
        if (lineDelimiter != null) {
            if (!LineDelimiter.AUTO.equals(lineDelimiter)) {
                this.charset = charset;
                this.delimiter = lineDelimiter;
                return;
            }
            throw new IllegalArgumentException("AUTO delimiter is not allowed for encoder.");
        }
        throw new IllegalArgumentException("delimiter");
    }
}
