package com.google.cloud.speech.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface SpeechContextOrBuilder extends MessageLiteOrBuilder {
    String getPhrases(int i7);

    ByteString getPhrasesBytes(int i7);

    int getPhrasesCount();

    List<String> getPhrasesList();
}
