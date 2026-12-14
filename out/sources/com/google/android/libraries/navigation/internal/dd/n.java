package com.google.android.libraries.navigation.internal.dd;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public enum n {
    UPDATE_FREQUENCY_NONE(0),
    UPDATE_FREQUENCY_SLOW(15),
    UPDATE_FREQUENCY_FAST(30);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22457d;

    n(int i7) {
        this.f22457d = (int) (i7 == 0 ? 0L : TimeUnit.SECONDS.toMicros(1L) / ((long) i7));
    }
}
