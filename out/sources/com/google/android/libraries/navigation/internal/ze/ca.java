package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f42353a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f42354b = null;

    public static ThreadFactory a(ca caVar) {
        String str = caVar.f42353a;
        return new bz(Executors.defaultThreadFactory(), str, str != null ? new AtomicLong(0L) : null, caVar.f42354b);
    }

    public final void b() {
        this.f42354b = Boolean.TRUE;
    }
}
