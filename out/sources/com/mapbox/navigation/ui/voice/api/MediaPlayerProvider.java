package com.mapbox.navigation.ui.voice.api;

import android.media.MediaPlayer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MediaPlayerProvider;", "", "()V", "retrieveMediaPlayer", "Landroid/media/MediaPlayer;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MediaPlayerProvider {

    @NotNull
    public static final MediaPlayerProvider INSTANCE = new MediaPlayerProvider();

    private MediaPlayerProvider() {
    }

    @NotNull
    public final MediaPlayer retrieveMediaPlayer() {
        return new MediaPlayer();
    }
}
