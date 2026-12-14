package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f29405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f29406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f29407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f29409e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.r f29410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f29411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final an f29412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f29413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f29414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final er f29415m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final an f29416n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f29417o;

    public b(com.google.android.libraries.geo.mapcore.api.model.r rVar, s sVar, long j7, an anVar, int i7, boolean z6, int i8, Integer num, Integer num2, er erVar, int i9, Integer num3, an anVar2) {
        if (rVar == null) {
            throw new NullPointerException("Null position");
        }
        this.f29410h = rVar;
        if (sVar == null) {
            throw new NullPointerException("Null pinType");
        }
        this.f29405a = sVar;
        this.f29411i = j7;
        this.f29412j = anVar;
        this.f29413k = i7;
        this.f29414l = z6;
        if (i8 == 0) {
            throw new NullPointerException("Null drawOrder");
        }
        this.f29417o = i8;
        if (num == null) {
            throw new NullPointerException("Null iconNamedStyleId");
        }
        this.f29406b = num;
        if (num2 == null) {
            throw new NullPointerException("Null layoutNamedStyleId");
        }
        this.f29407c = num2;
        if (erVar == null) {
            throw new NullPointerException("Null indoorLevelReferences");
        }
        this.f29415m = erVar;
        this.f29408d = i9;
        if (num3 == null) {
            throw new NullPointerException("Null imprecisionCircleNamedStyleId");
        }
        this.f29409e = num3;
        this.f29416n = anVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final int a() {
        return this.f29408d;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final int b() {
        return this.f29413k;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final long c() {
        return this.f29411i;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final s d() {
        return this.f29405a;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final com.google.android.libraries.geo.mapcore.api.model.r e() {
        return this.f29410h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f29410h.equals(pVar.e()) && this.f29405a.equals(pVar.d()) && this.f29411i == pVar.c() && this.f29412j.equals(pVar.g()) && this.f29413k == pVar.b() && this.f29414l == pVar.l() && this.f29417o == pVar.m()) {
                pVar.n();
                if (this.f29406b.equals(pVar.i()) && this.f29407c.equals(pVar.k()) && ht.i(this.f29415m, pVar.h())) {
                    pVar.o();
                    pVar.q();
                    pVar.p();
                    if (this.f29408d == pVar.a() && this.f29409e.equals(pVar.j()) && this.f29416n.equals(pVar.f())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final an f() {
        return this.f29416n;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final an g() {
        return this.f29412j;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final er h() {
        return this.f29415m;
    }

    public final int hashCode() {
        int iHashCode = ((this.f29410h.hashCode() ^ 1000003) * 1000003) ^ this.f29405a.hashCode();
        int i7 = true != this.f29414l ? 1237 : 1231;
        long j7 = this.f29411i;
        return (((((((((((((((((((((((((iHashCode * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ 2040732332) * 1000003) ^ this.f29413k) * 1000003) ^ i7) * 1000003) ^ this.f29417o) * (-721379959)) ^ this.f29406b.hashCode()) * 1000003) ^ this.f29407c.hashCode()) * 1000003) ^ this.f29415m.hashCode()) * (-721379959)) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ this.f29408d) * 1000003) ^ this.f29409e.hashCode()) * 1000003) ^ 2040732332;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final Integer i() {
        return this.f29406b;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final Integer j() {
        return this.f29409e;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final Integer k() {
        return this.f29407c;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final boolean l() {
        return this.f29414l;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final int m() {
        return this.f29417o;
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final void n() {
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final void o() {
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final void p() {
    }

    @Override // com.google.android.libraries.navigation.internal.np.p
    public final void q() {
    }

    public final String toString() {
        String string = this.f29410h.toString();
        String string2 = this.f29405a.toString();
        String str = this.f29417o != 1 ? "PLACEMARK" : "LAYER_MARKERS";
        boolean z6 = this.f29414l;
        int i7 = this.f29413k;
        long j7 = this.f29411i;
        Integer num = this.f29406b;
        Integer num2 = this.f29407c;
        er erVar = this.f29415m;
        int i8 = this.f29408d;
        Integer num3 = this.f29409e;
        return "MapPinState{position=" + string + ", pinType=" + string2 + ", fprint=" + j7 + ", mid=Optional.absent(), ordinal=" + i7 + ", anchorAtBottom=" + z6 + ", drawOrder=" + str + ", icon=" + BuildConfig.TRAVIS + ", iconNamedStyleId=" + num + ", layoutNamedStyleId=" + num2 + ", indoorLevelReferences=" + erVar.toString() + ", primaryVeType=" + BuildConfig.TRAVIS + ", searchResult=false, placemarkFinalResult=false, imprecisionCircleInMeters=" + i8 + ", imprecisionCircleNamedStyleId=" + num3 + ", annotationTarget=Optional.absent()}";
    }
}
