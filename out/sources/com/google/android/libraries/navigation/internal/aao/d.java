package com.google.android.libraries.navigation.internal.aao;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aau.k;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f7968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f7970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f7978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7979l;

    public d() {
        s.h(90.0d, "maxFovYDeg");
        this.f7968a = 90.0d;
        this.f7979l = Integer.MAX_VALUE;
        this.f7969b = false;
        this.f7970c = null;
        this.f7971d = 0.0f;
        this.f7972e = 0.0f;
        this.f7973f = 0;
        this.f7974g = 0;
        this.f7975h = false;
        this.f7976i = 0;
        this.f7977j = 0;
        this.f7978k = 0.0d;
    }

    public final void a() {
        int iMin;
        if (this.f7969b && this.f7975h) {
            double d7 = (((double) this.f7973f) / 180.0d) / (((double) this.f7977j) / this.f7978k);
            if (d7 == 0.0d) {
                iMin = Integer.MAX_VALUE;
            } else {
                iMin = Math.min(this.f7974g, Math.max(0, (int) (Math.log(d7) / k.f8358a)) + 2);
            }
            this.f7979l = iMin;
        }
    }

    public final String toString() {
        aj ajVarE = aj.f(this).a("maxFovYDeg", 90.0d).e("hasPanoData", this.f7969b);
        ajVarE.g("panoId", this.f7970c);
        return ajVarE.b("minTiltVisibleDeg", this.f7971d).b("maxTiltVisibleDeg", this.f7972e).c("originalImageHeightPx", this.f7973f).c("originalImageMaxTileZoom", this.f7974g).e("hasViewData", this.f7975h).c("viewWidthPx", this.f7976i).c("viewHeightPx", this.f7977j).a("unzoomedFovYDeg", this.f7978k).c("currMaxZoomLevel", this.f7979l).toString();
    }
}
