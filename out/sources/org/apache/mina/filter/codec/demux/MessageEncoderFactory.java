package org.apache.mina.filter.codec.demux;

/* JADX INFO: loaded from: classes8.dex */
public interface MessageEncoderFactory<T> {
    MessageEncoder<T> getEncoder() throws Exception;
}
