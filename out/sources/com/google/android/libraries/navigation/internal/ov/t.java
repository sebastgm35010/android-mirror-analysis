package com.google.android.libraries.navigation.internal.ov;

import android.annotation.SuppressLint;
import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends p {
    public t(j jVar, float f7, float f8) {
        super(2, jVar, f7, f8);
        this.f30279g = 0.05f;
        this.f30280h = (float) Math.tan(Math.toRadians(20.0d));
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final void c(n nVar) {
        this.f30205a.m(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    protected final boolean d(n nVar) {
        return this.f30205a.v(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final /* bridge */ /* synthetic */ boolean e() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.b
    public final boolean h(n nVar) {
        return this.f30205a.u(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.p, com.google.android.libraries.navigation.internal.ov.b
    @SuppressLint({"DefaultLocale"})
    public final /* bridge */ /* synthetic */ int i(long j7, Deque deque, List list) {
        return super.i(j7, deque, list);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.p
    protected final float j(float f7) {
        return Math.min(Math.abs(f7), (float) Math.abs(((double) Math.abs(f7)) - 3.141592653589793d));
    }

    @Override // com.google.android.libraries.navigation.internal.ov.p
    protected final float k(h hVar, int i7) {
        return hVar.c(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.p
    protected final float l(h hVar, int i7) {
        return hVar.b(i7);
    }
}
