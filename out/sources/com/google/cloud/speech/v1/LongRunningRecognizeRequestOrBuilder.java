package com.google.cloud.speech.v1;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface LongRunningRecognizeRequestOrBuilder extends MessageLiteOrBuilder {
    RecognitionAudio getAudio();

    RecognitionConfig getConfig();

    boolean hasAudio();

    boolean hasConfig();
}
