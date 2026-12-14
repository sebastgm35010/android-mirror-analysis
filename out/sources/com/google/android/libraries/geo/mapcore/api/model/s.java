package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f3767a = Double.POSITIVE_INFINITY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f3768b = Double.NEGATIVE_INFINITY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f3769c = Double.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f3770d = Double.NaN;

    public final boolean a() {
        return Double.isNaN(this.f3769c);
    }

    public final void b(r rVar) {
        double d7 = this.f3767a;
        double d8 = rVar.f3765a;
        this.f3767a = Math.min(d7, d8);
        this.f3768b = Math.max(this.f3768b, d8);
        double d9 = rVar.f3766b;
        if (a()) {
            this.f3769c = d9;
            this.f3770d = d9;
            return;
        }
        double d10 = this.f3769c;
        double d11 = this.f3770d;
        if (d10 <= d11) {
            if (d10 <= d9 && d9 <= d11) {
                return;
            }
        } else if (d10 <= d9 || d9 <= d11) {
            return;
        }
        if (((d10 - d9) + 360.0d) % 360.0d < ((d9 - d11) + 360.0d) % 360.0d) {
            this.f3769c = d9;
        } else {
            this.f3770d = d9;
        }
    }
}
