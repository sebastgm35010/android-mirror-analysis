package com.google.android.libraries.navigation.internal.aag;

import android.view.MotionEvent;
import com.google.android.libraries.navigation.internal.aad.s;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MotionEvent f7034a;

    public a(MotionEvent motionEvent) {
        s.j(motionEvent);
        this.f7034a = motionEvent;
    }

    private final void k() {
        s.k(this.f7034a, "Event has been recycled.");
    }

    @Override // com.google.android.libraries.navigation.internal.aag.g
    public final float a(int i7) {
        k();
        return this.f7034a.getX(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.g
    public final float b() {
        k();
        return com.google.android.libraries.navigation.internal.aad.e.f6095e;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.g
    public final float c(int i7) {
        k();
        return this.f7034a.getY(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.g
    public final float d() {
        k();
        return com.google.android.libraries.navigation.internal.aad.e.f6096f;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.g
    public final int e() {
        k();
        return this.f7034a.getPointerCount();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.g
    public final long f() {
        k();
        return this.f7034a.getEventTime();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.g
    public final void g() {
        k();
        this.f7034a.recycle();
        this.f7034a = null;
    }
}
