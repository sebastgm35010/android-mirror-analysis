package com.google.logging.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface UpdateSinkRequestOrBuilder extends MessageLiteOrBuilder {
    LogSink getSink();

    String getSinkName();

    ByteString getSinkNameBytes();

    boolean hasSink();
}
