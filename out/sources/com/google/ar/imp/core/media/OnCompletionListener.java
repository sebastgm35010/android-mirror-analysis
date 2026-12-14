package com.google.ar.imp.core.media;

import android.media.MediaPlayer;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
class OnCompletionListener implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42854a;

    @UsedByNative
    public OnCompletionListener(long j7) {
        this.f42854a = j7;
    }

    private static native void nOnCompletion(long j7);

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        nOnCompletion(this.f42854a);
    }
}
