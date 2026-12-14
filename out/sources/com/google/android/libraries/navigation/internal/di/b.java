package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.afb.he;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f22637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f22638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afb.as f22640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22644h;

    public b(float f7, m mVar, float f8, com.google.android.libraries.navigation.internal.afb.as asVar, float f9, float f10, boolean z6, int i7) {
        this.f22637a = f7;
        this.f22638b = mVar;
        this.f22639c = f8;
        this.f22640d = asVar;
        this.f22641e = f9;
        this.f22642f = f10;
        this.f22643g = z6;
        this.f22644h = i7;
    }

    private final double e(double d7) {
        return Math.min(this.f22642f, Math.max(this.f22641e, d7));
    }

    private static double f(m mVar, double d7, double d8) {
        if (d7 >= d8) {
            return 0.0d;
        }
        return mVar.a(d8) - mVar.a(d7);
    }

    final double a(double d7, double d8) {
        if (this.f22637a != 0.0d) {
            double dE = e(d7);
            double dE2 = e(d8);
            double dF = f(this.f22638b, this.f22641e, this.f22642f);
            if (dF != 0.0d) {
                return (((double) this.f22637a) * f(this.f22638b, dE, dE2)) / dF;
            }
        }
        return 0.0d;
    }

    public final float b() {
        return (float) a(this.f22641e, this.f22642f);
    }

    public final he c() {
        return this.f22640d.g();
    }

    public final String d() {
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this).b("prob", this.f22637a);
        akVarB.g("posDistnAlongSeg", this.f22638b);
        akVarB.g(DirectionsCriteria.ANNOTATION_SPEED, decimalFormat.format(this.f22639c));
        akVarB.g("segStartDistAlongRoute", this.f22640d);
        akVarB.g("distLength", decimalFormat.format(this.f22642f - this.f22641e));
        return akVarB.e(DirectionsCriteria.EXCLUDE_TUNNEL, this.f22643g).toString();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this).b("probability", this.f22637a);
        akVarB.g("positionDistributionAlongSegment", this.f22638b);
        com.google.android.libraries.navigation.internal.ya.ak akVarB2 = akVarB.b(DirectionsCriteria.ANNOTATION_SPEED, this.f22639c);
        akVarB2.g("segmentStartDistanceAlongRoute", this.f22640d);
        return akVarB2.b("truncationLower", this.f22641e).b("truncationUpper", this.f22642f).e("onTunnelSegment", this.f22643g).toString();
    }
}
