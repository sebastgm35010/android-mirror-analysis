package org.apache.ftpserver.listener.nio;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolEncoderAdapter;
import org.apache.mina.filter.codec.ProtocolEncoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public class FtpResponseEncoder extends ProtocolEncoderAdapter {
    private static final CharsetEncoder ENCODER = Charset.forName("UTF-8").newEncoder();

    @Override // org.apache.mina.filter.codec.ProtocolEncoder
    public void encode(IoSession ioSession, Object obj, ProtocolEncoderOutput protocolEncoderOutput) throws Exception {
        String string = obj.toString();
        IoBuffer autoExpand = IoBuffer.allocate(string.length()).setAutoExpand(true);
        autoExpand.putString(string, ENCODER);
        autoExpand.flip();
        protocolEncoderOutput.write(autoExpand);
    }
}
