package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
final class bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32518d;

    public bg(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        int i7 = zVar.f3783a;
        this.f32515a = i7;
        int i8 = zVar.f3784b;
        this.f32516b = i8;
        this.f32517c = i7;
        this.f32518d = i8;
    }

    final void a(int i7, int i8) {
        if (i7 < this.f32515a) {
            this.f32515a = i7;
        }
        if (i8 < this.f32516b) {
            this.f32516b = i8;
        }
        if (i7 > this.f32517c) {
            this.f32517c = i7;
        }
        if (i8 > this.f32518d) {
            this.f32518d = i8;
        }
    }

    public final String toString() {
        return "[(" + this.f32515a + "," + this.f32516b + "),(" + this.f32517c + "," + this.f32518d + ")]";
    }

    public bg(bg bgVar) {
        this.f32515a = bgVar.f32515a;
        this.f32516b = bgVar.f32516b;
        this.f32517c = bgVar.f32517c;
        this.f32518d = bgVar.f32518d;
    }
}
