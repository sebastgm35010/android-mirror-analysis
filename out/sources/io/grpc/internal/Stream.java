package io.grpc.internal;

import io.grpc.Compressor;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface Stream {
    void flush();

    boolean isReady();

    void optimizeForDirectExecutor();

    void request(int i7);

    void setCompressor(Compressor compressor);

    void setMessageCompression(boolean z6);

    void writeMessage(InputStream inputStream);
}
