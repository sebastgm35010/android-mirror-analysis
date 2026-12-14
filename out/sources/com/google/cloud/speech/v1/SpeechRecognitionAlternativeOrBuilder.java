package com.google.cloud.speech.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface SpeechRecognitionAlternativeOrBuilder extends MessageLiteOrBuilder {
    float getConfidence();

    String getTranscript();

    ByteString getTranscriptBytes();

    WordInfo getWords(int i7);

    int getWordsCount();

    List<WordInfo> getWordsList();
}
