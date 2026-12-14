package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.internal.aak.dn;

/* JADX INFO: loaded from: classes4.dex */
public final class aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be f7766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7767b = false;

    public aw(be beVar) {
        this.f7766a = beVar;
    }

    public final synchronized double a() {
        j();
        return this.f7766a.a();
    }

    public final double b() {
        j();
        return this.f7766a.f7787a;
    }

    public final float c() {
        j();
        return this.f7766a.b();
    }

    public final CameraPosition d() {
        j();
        return this.f7766a.c();
    }

    public final LatLng e(float f7, float f8, boolean z6) {
        j();
        return this.f7766a.h(f7, f8, z6);
    }

    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.ak f(@Nullable com.google.android.libraries.navigation.internal.aad.ak akVar) {
        j();
        return this.f7766a.j(akVar);
    }

    public final com.google.android.libraries.navigation.internal.aad.ak g() {
        j();
        return this.f7766a.k();
    }

    @NonNull
    public final synchronized dn h(com.google.android.libraries.navigation.internal.aad.ak akVar) {
        j();
        return this.f7766a.m(akVar);
    }

    public final ac i() {
        j();
        return this.f7766a.o();
    }

    public final void j() {
        if (this.f7767b) {
            throw new IllegalStateException("called outside of scope");
        }
    }

    public final void k(Float f7) {
        j();
        this.f7766a.v(f7);
    }
}
