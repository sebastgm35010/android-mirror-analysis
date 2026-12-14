package com.google.android.libraries.navigation.internal.xr;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum a implements bm {
    IDLE(0),
    LISTENING(1),
    RECORDING(2),
    PROCESSING(3),
    PLAYING_TTS(4);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f39304g;

    a(int i7) {
        this.f39304g = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f39304g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f39304g);
    }
}
