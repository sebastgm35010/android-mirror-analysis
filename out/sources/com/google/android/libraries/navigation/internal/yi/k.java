package com.google.android.libraries.navigation.internal.yi;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f40432a = new k();

    private k() {
    }

    @Override // com.google.android.libraries.navigation.internal.yi.e
    public final long a() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    public final String toString() {
        return "Default millisecond precision clock";
    }
}
