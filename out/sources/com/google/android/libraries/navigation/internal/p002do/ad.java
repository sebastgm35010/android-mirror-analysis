package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.dl.x;
import com.google.android.libraries.navigation.internal.it.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.ya.al;
import com.mapbox.navigation.copilot.MapboxCopilotImpl;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f22948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f22954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f22955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f22956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f22957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f22958l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f22959m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f22960n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f22961o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f22962p;

    public ad(long j7, long j8, x xVar, boolean z6, float[] fArr, float[] fArr2, float f7, float f8, float[] fArr3) {
        this.f22947a = j7;
        this.f22948b = j8;
        this.f22949c = xVar.f22878a;
        this.f22950d = xVar.f22879b;
        this.f22951e = xVar.f22880c;
        this.f22952f = xVar.f22881d;
        this.f22953g = z6;
        if (fArr != null) {
            this.f22954h = fArr[0];
            this.f22955i = fArr[1];
            this.f22956j = fArr[2];
        } else {
            this.f22954h = Float.NaN;
            this.f22955i = Float.NaN;
            this.f22956j = Float.NaN;
        }
        if (fArr2 != null) {
            this.f22957k = fArr2[0];
            this.f22958l = fArr2[1];
            this.f22959m = fArr2[2];
        } else {
            this.f22957k = Float.NaN;
            this.f22958l = Float.NaN;
            this.f22959m = Float.NaN;
        }
        this.f22960n = f7;
        this.f22961o = f8;
        this.f22962p = fArr3 != null ? fArr3[1] : Float.NaN;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        return new f("rotation-vector").g("timeMs", this.f22947a).g("timeNs", this.f22948b).l("gyroZOnly", this.f22953g).c("w", this.f22952f).c("x", this.f22949c).c("y", this.f22950d).c(bc.aJ, this.f22951e).j("gx", this.f22954h).j("gy", this.f22955i).j(MapboxCopilotImpl.GZ, this.f22956j).j("ay", this.f22962p).j("mx", this.f22957k).j("my", this.f22958l).j("mz", this.f22959m).j("maxRot", this.f22960n).j("maxAcc", this.f22961o);
    }

    public final String toString() {
        return al.b(this).d("timestampMs", this.f22947a).d("deltaTNs", this.f22948b).e("gyroZOnly", this.f22953g).b("x", this.f22949c).b("y", this.f22950d).b(bc.aJ, this.f22951e).b("w", this.f22952f).b("gx", this.f22954h).b("gy", this.f22955i).b(MapboxCopilotImpl.GZ, this.f22956j).b("ay", this.f22962p).b("mx", this.f22957k).b("my", this.f22958l).b("mz", this.f22959m).b("maxRateOfTurn", this.f22960n).b("maxAcceleration", this.f22961o).toString();
    }
}
