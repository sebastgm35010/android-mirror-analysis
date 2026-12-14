package com.google.android.libraries.navigation.internal.b;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f20444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final b f20445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ad f20446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20447d;

    public z(ad adVar) {
        this.f20447d = false;
        this.f20444a = null;
        this.f20445b = null;
        this.f20446c = adVar;
    }

    public final boolean a() {
        return this.f20446c == null;
    }

    public z(@Nullable Object obj, @Nullable b bVar) {
        this.f20447d = false;
        this.f20444a = obj;
        this.f20445b = bVar;
        this.f20446c = null;
    }
}
