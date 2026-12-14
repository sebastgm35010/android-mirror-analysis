package org.apache.mina.filter.codec;

import org.apache.mina.core.future.WriteFuture;

/* JADX INFO: loaded from: classes8.dex */
public interface ProtocolEncoderOutput {
    WriteFuture flush();

    void mergeAll();

    void write(Object obj);
}
