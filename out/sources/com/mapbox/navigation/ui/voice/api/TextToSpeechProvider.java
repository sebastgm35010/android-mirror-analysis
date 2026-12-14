package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/TextToSpeechProvider;", "", "()V", "getTextToSpeech", "Landroid/speech/tts/TextToSpeech;", "context", "Landroid/content/Context;", "onInitListener", "Landroid/speech/tts/TextToSpeech$OnInitListener;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TextToSpeechProvider {

    @NotNull
    public static final TextToSpeechProvider INSTANCE = new TextToSpeechProvider();

    private TextToSpeechProvider() {
    }

    @NotNull
    public final TextToSpeech getTextToSpeech(@NotNull Context context, @NotNull TextToSpeech.OnInitListener onInitListener) {
        Intrinsics.j(context, "context");
        Intrinsics.j(onInitListener, "onInitListener");
        return new TextToSpeech(context, onInitListener);
    }
}
