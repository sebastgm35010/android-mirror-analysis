package com.google.android.libraries.navigation.internal.ou;

import android.graphics.Bitmap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f30199a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f30200b = new ConcurrentHashMap();

    public final String a(Bitmap bitmap) {
        String str = "direct-bitmap://" + this.f30199a.incrementAndGet();
        this.f30200b.put(str, bitmap);
        return str;
    }

    public final void b(String str) {
        this.f30200b.remove(str);
    }
}
