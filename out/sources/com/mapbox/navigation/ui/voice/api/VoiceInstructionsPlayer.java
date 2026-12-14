package com.mapbox.navigation.ui.voice.api;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.SpeechVolume;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayer;", "", "clear", "", "play", "announcement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "callback", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPlayerCallback;", "shutdown", MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, "state", "Lcom/mapbox/navigation/ui/voice/model/SpeechVolume;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface VoiceInstructionsPlayer {
    void clear();

    void play(@NotNull SpeechAnnouncement announcement, @NotNull VoiceInstructionsPlayerCallback callback);

    void shutdown();

    void volume(@NotNull SpeechVolume state);
}
