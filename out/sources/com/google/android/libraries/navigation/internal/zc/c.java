package com.google.android.libraries.navigation.internal.zc;

import j$.time.Instant;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    INSTANCE;

    public static final Instant a() {
        return Instant.now();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "TimeSource.system()";
    }
}
