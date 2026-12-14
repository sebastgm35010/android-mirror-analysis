package com.google.logging.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface LogSinkOrBuilder extends MessageLiteOrBuilder {
    String getDestination();

    ByteString getDestinationBytes();

    String getFilter();

    ByteString getFilterBytes();

    String getName();

    ByteString getNameBytes();

    LogSink.VersionFormat getOutputVersionFormat();

    int getOutputVersionFormatValue();
}
