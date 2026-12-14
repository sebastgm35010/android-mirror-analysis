package com.google.android.libraries.navigation.internal.kv;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.kw.h f27921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Looper f27922b;

    public final n a() {
        if (this.f27921a == null) {
            this.f27921a = new com.google.android.libraries.navigation.internal.kw.h();
        }
        if (this.f27922b == null) {
            this.f27922b = Looper.getMainLooper();
        }
        return new n(this.f27921a, this.f27922b);
    }
}
