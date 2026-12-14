package com.mapbox.navigation.ui.voice.api;

import android.media.AudioAttributes;
import android.os.Build;
import com.mapbox.navigation.ui.voice.options.VoiceInstructionsPlayerOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributesProvider;", "", "()V", "retrievePlayerAttributes", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;", "options", "Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VoiceInstructionsPlayerAttributesProvider {

    @NotNull
    public static final VoiceInstructionsPlayerAttributesProvider INSTANCE = new VoiceInstructionsPlayerAttributesProvider();

    private VoiceInstructionsPlayerAttributesProvider() {
    }

    @NotNull
    public final VoiceInstructionsPlayerAttributes retrievePlayerAttributes(@NotNull VoiceInstructionsPlayerOptions options) {
        Intrinsics.j(options, "options");
        return Build.VERSION.SDK_INT >= 26 ? new VoiceInstructionsPlayerAttributes.OreoAndLaterAttributes(options, new AudioAttributes.Builder()) : new VoiceInstructionsPlayerAttributes.PreOreoAttributes(options);
    }
}
