package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class ku extends kr implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f40107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40108b;

    public ku(Object obj, int i7) {
        this.f40107a = obj;
        this.f40108b = i7;
        bo.d(i7, "count");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kp
    public final int a() {
        return this.f40108b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kp
    public final Object b() {
        return this.f40107a;
    }
}
