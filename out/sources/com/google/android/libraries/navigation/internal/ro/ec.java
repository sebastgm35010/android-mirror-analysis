package com.google.android.libraries.navigation.internal.ro;

import android.content.Context;
import android.speech.tts.TextToSpeech;

/* JADX INFO: loaded from: classes4.dex */
public final class ec {
    public static final TextToSpeech a(Context context, TextToSpeech.OnInitListener onInitListener) {
        return new TextToSpeech(context, onInitListener, "com.google.android.tts");
    }
}
