package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f3655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z f3660f;

    public ar(byte[] bArr) {
        this.f3656b = Integer.MAX_VALUE;
        this.f3657c = Integer.MIN_VALUE;
        this.f3658d = Integer.MIN_VALUE;
        this.f3659e = Integer.MAX_VALUE;
        this.f3655a = Math.toRadians(0.0d);
        this.f3660f = new z();
    }

    public final void a(r rVar) {
        z zVarZ;
        if (rVar == null || (zVarZ = z.z(rVar)) == null) {
            return;
        }
        this.f3660f.U(zVarZ);
        this.f3660f.S(this.f3655a);
        int i7 = this.f3657c;
        z zVar = this.f3660f;
        int i8 = zVar.f3783a;
        this.f3657c = Math.max(i7, i8);
        this.f3656b = Math.min(this.f3656b, i8);
        int i9 = this.f3659e;
        int i10 = zVar.f3784b;
        this.f3659e = Math.min(i9, i10);
        this.f3658d = Math.max(this.f3658d, i10);
    }

    public ar() {
        this(null);
    }
}
