package com.google.android.libraries.navigation.internal.kz;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Object f28169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28170e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ k f28171f;

    public d(k kVar, Object obj) {
        this.f28171f = kVar;
        this.f28169d = obj;
    }

    protected abstract void b();

    protected abstract void d();

    public final void e() {
        synchronized (this) {
            this.f28169d = null;
        }
    }

    public final void f() {
        e();
        synchronized (this.f28171f.f28188h) {
            this.f28171f.f28188h.remove(this);
        }
    }
}
