package org.apache.mina.filter.codec.demux;

import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolEncoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public interface MessageEncoder<T> {
    void encode(IoSession ioSession, T t6, ProtocolEncoderOutput protocolEncoderOutput) throws Exception;
}
