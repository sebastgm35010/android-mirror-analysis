package com.google.ar.imp.core.media;

import android.media.MediaPlayer;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
public class OnErrorListener implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42855a;

    @UsedByNative
    public OnErrorListener(long j7) {
        this.f42855a = j7;
    }

    private static native boolean nOnError(long j7, int i7, int i8);

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i7, int i8) {
        return nOnError(this.f42855a, i7, i8);
    }
}
