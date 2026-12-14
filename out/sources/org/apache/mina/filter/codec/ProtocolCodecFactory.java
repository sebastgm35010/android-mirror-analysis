package org.apache.mina.filter.codec;

import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public interface ProtocolCodecFactory {
    ProtocolDecoder getDecoder(IoSession ioSession) throws Exception;

    ProtocolEncoder getEncoder(IoSession ioSession) throws Exception;
}
