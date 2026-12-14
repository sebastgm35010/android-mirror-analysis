package com.google.cloud.speech.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface LongRunningRecognizeResponseOrBuilder extends MessageLiteOrBuilder {
    SpeechRecognitionResult getResults(int i7);

    int getResultsCount();

    List<SpeechRecognitionResult> getResultsList();
}
