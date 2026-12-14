package com.google.logging.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface CreateSinkRequestOrBuilder extends MessageLiteOrBuilder {
    String getProjectName();

    ByteString getProjectNameBytes();

    LogSink getSink();

    boolean hasSink();
}
