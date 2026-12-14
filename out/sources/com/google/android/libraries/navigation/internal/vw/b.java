package com.google.android.libraries.navigation.internal.vw;

import com.google.android.libraries.navigation.internal.ze.d;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f38120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Runnable f38121b = null;

    public b(Object obj, Runnable runnable) {
        this.f38120a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    public final String am() {
        Object obj = this.f38120a;
        return obj == null ? "" : obj.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    public final boolean an(Throwable th) {
        return super.an(th);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        this.f38120a = null;
        this.f38121b = null;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    public final boolean d(Object obj) {
        return super.d(obj);
    }
}
