package com.google.android.libraries.navigation.internal.rg;

import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.bs.ab;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.di.w;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.places.api.model.PlaceTypes;
import j$.time.Duration;
import java.util.Arrays;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Duration f34053a = Duration.ofSeconds(-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bd f34054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn f34055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ab f34062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f34063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f34064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f34065m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ab f34066n;

    public b(a aVar) {
        this.f34054b = aVar.f34040a;
        this.f34055c = aVar.f34041b;
        this.f34056d = aVar.f34042c;
        this.f34057e = aVar.f34043d;
        this.f34058f = aVar.f34044e;
        this.f34059g = aVar.f34046g;
        this.f34060h = aVar.f34047h;
        this.f34061i = aVar.f34045f;
        this.f34066n = aVar.f34048i;
        this.f34062j = aVar.f34049j;
        this.f34063k = aVar.f34050k;
        this.f34064l = aVar.f34051l;
        this.f34065m = aVar.f34052m;
    }

    public final double a() {
        int i7;
        if (this.f34055c == null || (i7 = this.f34060h) == -1) {
            return 0.0d;
        }
        return this.f34054b.H - i7;
    }

    public final int b() {
        return (int) this.f34066n.c().getSeconds();
    }

    public final int c() {
        return (int) this.f34062j.c().getSeconds();
    }

    public final au d(float f7) {
        int i7 = this.f34057e;
        if (i7 < 0) {
            bn bnVar = this.f34055c;
            if (bnVar == null) {
                return null;
            }
            i7 = bnVar.f21043k;
        }
        int i8 = i7 + 1;
        au auVarC = this.f34054b.C();
        if (i8 >= auVarC.a()) {
            return null;
        }
        if (f7 < 0.0f) {
            return new au(auVarC, i8, auVarC.a());
        }
        return new au(auVarC, i8, Math.min(auVarC.a(), this.f34054b.h(this.f34054b.a(i8) + ((double) f7)) + 1));
    }

    public final ig.a e() {
        return this.f34054b.I();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return am.a(this.f34054b, bVar.f34054b) && am.a(this.f34055c, bVar.f34055c) && this.f34057e == bVar.f34057e && this.f34058f == bVar.f34058f && this.f34059g == bVar.f34059g && this.f34060h == bVar.f34060h && am.a(this.f34066n, bVar.f34066n) && am.a(this.f34062j, bVar.f34062j) && am.a(this.f34065m, bVar.f34065m) && this.f34063k == bVar.f34063k && this.f34064l == bVar.f34064l;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34054b, this.f34055c, Integer.valueOf(this.f34057e), Integer.valueOf(this.f34058f), Integer.valueOf(this.f34059g), Integer.valueOf(this.f34060h), this.f34066n, this.f34062j, Boolean.valueOf(this.f34063k), Boolean.valueOf(this.f34064l), this.f34065m});
    }

    public final String toString() {
        ak akVar = new ak(b.class.getSimpleName());
        akVar.g(PlaceTypes.ROUTE, this.f34054b);
        bn bnVar = this.f34055c;
        ak akVarC = akVar.c("curStep", bnVar == null ? -1 : bnVar.f21041i).c("curSegment", this.f34057e).c("metersToNextStep", this.f34058f).c("secondsToNextStep", this.f34059g).c("metersRemaining", this.f34060h).c("metersRemainingToNextDestination", this.f34061i);
        akVarC.g("combinedSecondsRemaining", this.f34066n);
        akVarC.g("combinedSecondsRemainingToNextDestination", this.f34062j);
        ak akVarE = akVarC.e("isOnRoute", this.f34063k).e("routeCompletedSuccessfully", this.f34064l);
        akVarE.g(EasyDriveProp.LOC, this.f34065m);
        return akVarE.toString();
    }
}
