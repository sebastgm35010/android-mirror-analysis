package com.google.ar.imp.core.media;

import android.media.MediaPlayer;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
class OnPreparedListener implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42857a;

    @UsedByNative
    public OnPreparedListener(long j7) {
        this.f42857a = j7;
    }

    private static native void nOnPrepared(long j7);

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        nOnPrepared(this.f42857a);
    }
}
