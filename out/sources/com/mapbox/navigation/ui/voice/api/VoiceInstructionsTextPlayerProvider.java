package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsTextPlayerProvider;", "", "()V", "retrieveVoiceInstructionsTextPlayer", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsTextPlayer;", "context", "Landroid/content/Context;", bc.N, "", "playerAttributes", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VoiceInstructionsTextPlayerProvider {

    @NotNull
    public static final VoiceInstructionsTextPlayerProvider INSTANCE = new VoiceInstructionsTextPlayerProvider();

    private VoiceInstructionsTextPlayerProvider() {
    }

    @NotNull
    public final VoiceInstructionsTextPlayer retrieveVoiceInstructionsTextPlayer(@NotNull Context context, @NotNull String language, @NotNull VoiceInstructionsPlayerAttributes playerAttributes) {
        Intrinsics.j(context, "context");
        Intrinsics.j(language, "language");
        Intrinsics.j(playerAttributes, "playerAttributes");
        return new VoiceInstructionsTextPlayer(context, language, playerAttributes);
    }
}
