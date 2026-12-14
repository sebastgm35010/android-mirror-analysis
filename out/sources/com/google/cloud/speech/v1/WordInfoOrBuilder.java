package com.google.cloud.speech.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.Duration;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface WordInfoOrBuilder extends MessageLiteOrBuilder {
    Duration getEndTime();

    Duration getStartTime();

    String getWord();

    ByteString getWordBytes();

    boolean hasEndTime();

    boolean hasStartTime();
}
