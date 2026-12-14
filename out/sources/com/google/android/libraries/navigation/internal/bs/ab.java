package com.google.android.libraries.navigation.internal.bs;

import j$.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ab {
    public abstract Duration a();

    public abstract Duration b();

    public final Duration c() {
        Duration durationA = a();
        return durationA != null ? durationA : b();
    }

    public final boolean d() {
        return a() != null;
    }
}
