package com.google.cloud.speech.v1;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface StreamingRecognitionConfigOrBuilder extends MessageLiteOrBuilder {
    RecognitionConfig getConfig();

    boolean getInterimResults();

    boolean getSingleUtterance();

    boolean hasConfig();
}
