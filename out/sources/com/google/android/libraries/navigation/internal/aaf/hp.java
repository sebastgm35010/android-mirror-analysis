package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.StrokeStyle;

/* JADX INFO: loaded from: classes4.dex */
public final class hp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StrokeStyle.Builder f6929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gz f6930b;

    public hp(StrokeStyle strokeStyle, z zVar) {
        this.f6929a = new StrokeStyle.Builder(strokeStyle);
        this.f6930b = strokeStyle.getStamp() != null ? new gz(strokeStyle.getStamp(), zVar) : null;
    }

    public final float a() {
        return this.f6929a.build().f3573a;
    }

    public final int b() {
        return ((Integer) this.f6929a.a().first).intValue();
    }

    public final void c(boolean z6) {
        this.f6929a.f3581d = z6;
    }

    public final void d(float f7) {
        this.f6929a.f3578a = f7;
    }

    public final boolean e() {
        return this.f6929a.f3581d;
    }
}
