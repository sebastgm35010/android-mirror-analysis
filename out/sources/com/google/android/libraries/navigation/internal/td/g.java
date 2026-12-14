package com.google.android.libraries.navigation.internal.td;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes4.dex */
final class g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f36462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Typeface f36464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f36469h;

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final r a() {
        Typeface typeface;
        if (this.f36469h == 63 && (typeface = this.f36464c) != null) {
            return new h(this.f36462a, this.f36463b, typeface, this.f36465d, this.f36466e, this.f36467f, this.f36468g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f36469h & 1) == 0) {
            sb.append(" textSize");
        }
        if ((this.f36469h & 2) == 0) {
            sb.append(" textStyle");
        }
        if (this.f36464c == null) {
            sb.append(" typeface");
        }
        if ((this.f36469h & 4) == 0) {
            sb.append(" prepositionTextSize");
        }
        if ((this.f36469h & 8) == 0) {
            sb.append(" prepositionTextStyle");
        }
        if ((this.f36469h & 16) == 0) {
            sb.append(" nonCriticalTextSize");
        }
        if ((this.f36469h & 32) == 0) {
            sb.append(" nonCriticalTextStyle");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final void b(int i7) {
        this.f36467f = i7;
        this.f36469h = (byte) (this.f36469h | 16);
    }

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final void c(int i7) {
        this.f36468g = i7;
        this.f36469h = (byte) (this.f36469h | 32);
    }

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final void d(int i7) {
        this.f36465d = i7;
        this.f36469h = (byte) (this.f36469h | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final void e(int i7) {
        this.f36466e = i7;
        this.f36469h = (byte) (this.f36469h | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final void f(int i7) {
        this.f36462a = i7;
        this.f36469h = (byte) (this.f36469h | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final void g(int i7) {
        this.f36463b = i7;
        this.f36469h = (byte) (this.f36469h | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.td.q
    public final void h(Typeface typeface) {
        if (typeface == null) {
            throw new NullPointerException("Null typeface");
        }
        this.f36464c = typeface;
    }
}
