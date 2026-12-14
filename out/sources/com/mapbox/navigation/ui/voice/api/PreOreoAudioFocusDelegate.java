package com.mapbox.navigation.ui.voice.api;

import android.media.AudioManager;
import com.mapbox.navigation.ui.voice.model.AudioFocusOwner;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/PreOreoAudioFocusDelegate;", "Lcom/mapbox/navigation/ui/voice/api/AsyncAudioFocusDelegate;", "audioManager", "Landroid/media/AudioManager;", "playerAttributes", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;", "(Landroid/media/AudioManager;Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;)V", "abandonFocus", "", "callback", "Lcom/mapbox/navigation/ui/voice/api/AudioFocusRequestCallback;", "requestFocus", "owner", "Lcom/mapbox/navigation/ui/voice/model/AudioFocusOwner;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PreOreoAudioFocusDelegate implements AsyncAudioFocusDelegate {

    @NotNull
    private final AudioManager audioManager;

    @NotNull
    private final VoiceInstructionsPlayerAttributes playerAttributes;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AudioFocusOwner.values().length];
            iArr[AudioFocusOwner.MediaPlayer.ordinal()] = 1;
            iArr[AudioFocusOwner.TextToSpeech.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PreOreoAudioFocusDelegate(@NotNull AudioManager audioManager, @NotNull VoiceInstructionsPlayerAttributes playerAttributes) {
        Intrinsics.j(audioManager, "audioManager");
        Intrinsics.j(playerAttributes, "playerAttributes");
        this.audioManager = audioManager;
        this.playerAttributes = playerAttributes;
    }

    @Override // com.mapbox.navigation.ui.voice.api.AsyncAudioFocusDelegate
    public void abandonFocus(@NotNull AudioFocusRequestCallback callback) {
        Intrinsics.j(callback, "callback");
        callback.invoke(this.audioManager.abandonAudioFocus(null) == 1);
    }

    @Override // com.mapbox.navigation.ui.voice.api.AsyncAudioFocusDelegate
    public void requestFocus(@NotNull AudioFocusOwner owner, @NotNull AudioFocusRequestCallback callback) {
        int streamType;
        Intrinsics.j(owner, "owner");
        Intrinsics.j(callback, "callback");
        int i7 = WhenMappings.$EnumSwitchMapping$0[owner.ordinal()];
        boolean z6 = true;
        if (i7 == 1) {
            streamType = this.playerAttributes.getOptions().getStreamType();
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            streamType = this.playerAttributes.getOptions().getTtsStreamType();
        }
        int iRequestAudioFocus = this.audioManager.requestAudioFocus(null, streamType, this.playerAttributes.getOptions().getFocusGain());
        if (iRequestAudioFocus != 1 && iRequestAudioFocus != 2) {
            z6 = false;
        }
        callback.invoke(z6);
    }
}
