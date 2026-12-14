package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.navigation.ui.voice.options.VoiceInstructionsPlayerOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/AudioFocusDelegateProvider;", "", "()V", "defaultAudioFocusDelegate", "Lcom/mapbox/navigation/ui/voice/api/AsyncAudioFocusDelegate;", "context", "Landroid/content/Context;", "options", "Lcom/mapbox/navigation/ui/voice/options/VoiceInstructionsPlayerOptions;", "audioManager", "Landroid/media/AudioManager;", "playerAttributes", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AudioFocusDelegateProvider {

    @NotNull
    public static final AudioFocusDelegateProvider INSTANCE = new AudioFocusDelegateProvider();

    private AudioFocusDelegateProvider() {
    }

    @NotNull
    public final AsyncAudioFocusDelegate defaultAudioFocusDelegate(@NotNull Context context, @NotNull VoiceInstructionsPlayerOptions options) {
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
        Object systemService = context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (systemService != null) {
            return defaultAudioFocusDelegate((AudioManager) systemService, VoiceInstructionsPlayerAttributesProvider.INSTANCE.retrievePlayerAttributes(options));
        }
        throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
    }

    @NotNull
    public final AsyncAudioFocusDelegate defaultAudioFocusDelegate(@NotNull AudioManager audioManager, @NotNull VoiceInstructionsPlayerAttributes playerAttributes) {
        Intrinsics.j(audioManager, "audioManager");
        Intrinsics.j(playerAttributes, "playerAttributes");
        if (Build.VERSION.SDK_INT >= 26) {
            return new OreoAndLaterAudioFocusDelegate(audioManager, playerAttributes);
        }
        return new PreOreoAudioFocusDelegate(audioManager, playerAttributes);
    }
}
