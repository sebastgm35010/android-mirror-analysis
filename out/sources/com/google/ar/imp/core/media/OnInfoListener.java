package com.google.ar.imp.core.media;

import android.media.MediaPlayer;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
public class OnInfoListener implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42856a;

    @UsedByNative
    public OnInfoListener(long j7) {
        this.f42856a = j7;
    }

    private static native boolean nOnInfo(long j7, int i7, int i8);

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i7, int i8) {
        return nOnInfo(this.f42856a, i7, i8);
    }
}
