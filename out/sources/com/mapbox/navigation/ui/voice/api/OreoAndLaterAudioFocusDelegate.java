package com.mapbox.navigation.ui.voice.api;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;
import com.mapbox.navigation.ui.voice.model.AudioFocusOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(api = 26)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/OreoAndLaterAudioFocusDelegate;", "Lcom/mapbox/navigation/ui/voice/api/AsyncAudioFocusDelegate;", "audioManager", "Landroid/media/AudioManager;", "playerAttributes", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;", "(Landroid/media/AudioManager;Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerAttributes;)V", "audioFocusOwner", "Lcom/mapbox/navigation/ui/voice/model/AudioFocusOwner;", "abandonFocus", "", "callback", "Lcom/mapbox/navigation/ui/voice/api/AudioFocusRequestCallback;", "buildAudioFocusRequest", "Landroid/media/AudioFocusRequest;", "kotlin.jvm.PlatformType", "owner", "requestFocus", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OreoAndLaterAudioFocusDelegate implements AsyncAudioFocusDelegate {

    @NotNull
    private AudioFocusOwner audioFocusOwner;

    @NotNull
    private final AudioManager audioManager;

    @NotNull
    private final VoiceInstructionsPlayerAttributes playerAttributes;

    public OreoAndLaterAudioFocusDelegate(@NotNull AudioManager audioManager, @NotNull VoiceInstructionsPlayerAttributes playerAttributes) {
        Intrinsics.j(audioManager, "audioManager");
        Intrinsics.j(playerAttributes, "playerAttributes");
        this.audioManager = audioManager;
        this.playerAttributes = playerAttributes;
        this.audioFocusOwner = AudioFocusOwner.MediaPlayer;
    }

    private final AudioFocusRequest buildAudioFocusRequest(AudioFocusOwner owner, VoiceInstructionsPlayerAttributes playerAttributes) {
        com.google.android.exoplayer2.j.a();
        AudioFocusRequest.Builder builderA = com.google.android.exoplayer2.h.a(playerAttributes.getOptions().getFocusGain());
        playerAttributes.applyOn$libnavui_voice_release(owner, builderA);
        return builderA.build();
    }

    @Override // com.mapbox.navigation.ui.voice.api.AsyncAudioFocusDelegate
    public void abandonFocus(@NotNull AudioFocusRequestCallback callback) {
        Intrinsics.j(callback, "callback");
        callback.invoke(this.audioManager.abandonAudioFocusRequest(buildAudioFocusRequest(this.audioFocusOwner, this.playerAttributes)) == 1);
    }

    @Override // com.mapbox.navigation.ui.voice.api.AsyncAudioFocusDelegate
    public void requestFocus(@NotNull AudioFocusOwner owner, @NotNull AudioFocusRequestCallback callback) {
        Intrinsics.j(owner, "owner");
        Intrinsics.j(callback, "callback");
        this.audioFocusOwner = owner;
        int iRequestAudioFocus = this.audioManager.requestAudioFocus(buildAudioFocusRequest(owner, this.playerAttributes));
        boolean z6 = true;
        if (iRequestAudioFocus != 1 && iRequestAudioFocus != 2) {
            z6 = false;
        }
        callback.invoke(z6);
    }
}
