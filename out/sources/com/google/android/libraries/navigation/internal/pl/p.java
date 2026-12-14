package com.google.android.libraries.navigation.internal.pl;

import com.google.android.libraries.navigation.internal.ps.aq;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f32033a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public aq f32034b;

    public p(aq aqVar) {
        this.f32034b = aqVar;
    }

    public final synchronized void a() {
        this.f32033a++;
    }

    public final synchronized void b(aq aqVar) {
        this.f32034b = aqVar;
        a();
    }
}
