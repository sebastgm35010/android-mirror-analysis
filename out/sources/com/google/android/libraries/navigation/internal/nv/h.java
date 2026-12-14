package com.google.android.libraries.navigation.internal.nv;

import com.google.android.libraries.navigation.internal.aef.kg;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg f29641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f29645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f29646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f29647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f29648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f29649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f29650l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f29651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f29652n;

    public h(float f7, float f8, int i7, boolean z6, boolean z7, kg kgVar, int i8, int i9, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f29645g = f7;
        this.f29646h = f8;
        this.f29647i = i7;
        this.f29639a = z6;
        this.f29640b = z7;
        this.f29641c = kgVar;
        this.f29642d = i8;
        this.f29648j = i9;
        this.f29649k = z8;
        this.f29650l = z9;
        this.f29651m = z10;
        this.f29652n = z11;
        this.f29643e = z12;
        this.f29644f = z13;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final float a() {
        return this.f29645g;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final float b() {
        return this.f29646h;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final int c() {
        return this.f29642d;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final int d() {
        return this.f29648j;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final int e() {
        return this.f29647i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (Float.floatToIntBits(this.f29645g) == Float.floatToIntBits(vVar.a()) && Float.floatToIntBits(this.f29646h) == Float.floatToIntBits(vVar.b()) && this.f29647i == vVar.e() && this.f29639a == vVar.m() && this.f29640b == vVar.h() && this.f29641c.equals(vVar.f()) && this.f29642d == vVar.c() && this.f29648j == vVar.d() && this.f29649k == vVar.n() && this.f29650l == vVar.i() && this.f29651m == vVar.g() && this.f29652n == vVar.j() && this.f29643e == vVar.k() && this.f29644f == vVar.l()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final kg f() {
        return this.f29641c;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean g() {
        return this.f29651m;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean h() {
        return this.f29640b;
    }

    public final int hashCode() {
        int iN;
        int iFloatToIntBits = ((Float.floatToIntBits(this.f29645g) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f29646h);
        kg kgVar = this.f29641c;
        if (kgVar.G()) {
            iN = kgVar.n();
        } else {
            int iN2 = kgVar.ak;
            if (iN2 == 0) {
                iN2 = kgVar.n();
                kgVar.ak = iN2;
            }
            iN = iN2;
        }
        boolean z6 = this.f29640b;
        boolean z7 = this.f29639a;
        return (((((((((((((((((((((((iFloatToIntBits * 1000003) ^ this.f29647i) * 1000003) ^ (true != z7 ? 1237 : 1231)) * 1000003) ^ (true != z6 ? 1237 : 1231)) * 1000003) ^ iN) * 1000003) ^ this.f29642d) * 1000003) ^ this.f29648j) * 1000003) ^ (true != this.f29649k ? 1237 : 1231)) * 1000003) ^ (true != this.f29650l ? 1237 : 1231)) * 1000003) ^ (true != this.f29651m ? 1237 : 1231)) * 1000003) ^ (true != this.f29652n ? 1237 : 1231)) * 1000003) ^ (true != this.f29643e ? 1237 : 1231)) * 1000003) ^ (true != this.f29644f ? 1237 : 1231);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean i() {
        return this.f29650l;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean j() {
        return this.f29652n;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean k() {
        return this.f29643e;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean l() {
        return this.f29644f;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean m() {
        return this.f29639a;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.v
    public final boolean n() {
        return this.f29649k;
    }

    public final String toString() {
        return "TileFetchingConfigSettings{imageMagnificationRatio=" + this.f29645g + ", magnificationRatioDensityMultiplier=" + this.f29646h + ", trafficTileRefreshPeriodSec=" + this.f29647i + ", offlineBorderTiles=" + this.f29639a + ", disableBaseTileMemoryCache=" + this.f29640b + ", tileTypeExpirationParametersProto=" + String.valueOf(this.f29641c) + ", pertileDurationInMinutes=" + this.f29642d + ", staleOffroadDurationInMinutes=" + this.f29648j + ", useNavSpecificConfigsetInSatelliteNav=" + this.f29649k + ", disableTilePrefetchDuringAppStartup=" + this.f29650l + ", applyDrawModeBeforeEarlyFetching=" + this.f29651m + ", enableIndoorOverlayLoadsDefaultLevelTiles=" + this.f29652n + ", enablePaintRequestCensusTags=" + this.f29643e + ", enablePrefetchRequestTimeDeferrable=" + this.f29644f + "}";
    }
}
