package com.google.cloud.speech.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.rpc.Status;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface StreamingRecognizeResponseOrBuilder extends MessageLiteOrBuilder {
    Status getError();

    StreamingRecognitionResult getResults(int i7);

    int getResultsCount();

    List<StreamingRecognitionResult> getResultsList();

    StreamingRecognizeResponse.SpeechEventType getSpeechEventType();

    int getSpeechEventTypeValue();

    boolean hasError();
}
