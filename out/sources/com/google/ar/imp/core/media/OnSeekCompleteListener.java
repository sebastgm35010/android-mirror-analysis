package com.google.ar.imp.core.media;

import android.media.MediaPlayer;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
class OnSeekCompleteListener implements MediaPlayer.OnSeekCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42858a;

    @UsedByNative
    public OnSeekCompleteListener(long j7) {
        this.f42858a = j7;
    }

    private static native void nSeekComplete(long j7);

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        nSeekComplete(this.f42858a);
    }
}
