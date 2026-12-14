package com.google.logging.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface LogEntryOperationOrBuilder extends MessageLiteOrBuilder {
    boolean getFirst();

    String getId();

    ByteString getIdBytes();

    boolean getLast();

    String getProducer();

    ByteString getProducerBytes();
}
