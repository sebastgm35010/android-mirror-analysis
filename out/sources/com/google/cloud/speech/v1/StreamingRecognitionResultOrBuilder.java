package com.google.cloud.speech.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface StreamingRecognitionResultOrBuilder extends MessageLiteOrBuilder {
    SpeechRecognitionAlternative getAlternatives(int i7);

    int getAlternativesCount();

    List<SpeechRecognitionAlternative> getAlternativesList();

    boolean getIsFinal();

    float getStability();
}
