package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class fc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5081d;

    public fc(int i7, int i8, int i9, int i10) {
        this.f5078a = i7;
        this.f5079b = i8;
        this.f5080c = i9;
        this.f5081d = i10;
    }

    public final fc a(int i7) {
        return new fc(this.f5078a, this.f5079b, i7, this.f5081d);
    }

    public final String toString() {
        return this.f5078a + "," + this.f5079b + "," + this.f5081d + "," + this.f5080c;
    }

    public fc(int i7, int i8, int i9) {
        this(i7, i8, 0, i9);
    }
}
