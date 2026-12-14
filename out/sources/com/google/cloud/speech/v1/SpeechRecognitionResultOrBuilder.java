package com.google.cloud.speech.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface SpeechRecognitionResultOrBuilder extends MessageLiteOrBuilder {
    SpeechRecognitionAlternative getAlternatives(int i7);

    int getAlternativesCount();

    List<SpeechRecognitionAlternative> getAlternativesList();
}
