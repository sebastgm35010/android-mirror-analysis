package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f6705a = ml.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.ah f6706b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.af f6707c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.bp f6708d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.br f6709e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hw f6710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6711g;

    public fp(com.google.android.libraries.navigation.internal.aad.z zVar, hw hwVar) {
        this.f6711g = zVar;
        this.f6710f = hwVar;
    }

    public final void a(fo foVar) {
        this.f6705a.add(foVar);
    }

    public final void b(fo foVar) {
        this.f6705a.remove(foVar);
    }

    public final void c(@Nullable com.google.android.libraries.navigation.internal.lq.af afVar) {
        this.f6711g.a();
        this.f6707c = afVar;
    }

    public final void d(@Nullable com.google.android.libraries.navigation.internal.lq.ah ahVar) {
        this.f6711g.a();
        this.f6706b = ahVar;
    }

    public final void e(@Nullable com.google.android.libraries.navigation.internal.lq.bp bpVar) {
        this.f6711g.a();
        this.f6708d = bpVar;
    }

    public final void f(@Nullable com.google.android.libraries.navigation.internal.lq.br brVar) {
        this.f6711g.a();
        this.f6709e = brVar;
    }
}
