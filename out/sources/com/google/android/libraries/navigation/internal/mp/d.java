package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final StackTraceElement[] f28961c = new StackTraceElement[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cw f28962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StackTraceElement[] f28963b = f28961c;

    public d(cw cwVar) {
        this.f28962a = cwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.w
    public final cw a() {
        return this.f28962a;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.w
    public void b(cx cxVar, ck ckVar) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.mp.w
    public boolean c() {
        return false;
    }
}
