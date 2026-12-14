package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.abt.bt;
import com.google.android.libraries.navigation.internal.abt.bv;
import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.it.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bv f23024a;

    public aq(o oVar) {
        this.f23024a = oVar.o().H;
    }

    private static String d(bv bvVar) {
        String strG;
        String strG2;
        String strG3;
        String strG4;
        String strG5;
        ak akVarB = al.b(bvVar);
        String strG6 = null;
        if ((bvVar.f11029b & 1) != 0) {
            bt btVar = bvVar.f11030c;
            if (btVar == null) {
                btVar = bt.f11013a;
            }
            strG = g(btVar);
        } else {
            strG = null;
        }
        akVarB.g("snapped", strG);
        if ((bvVar.f11029b & 2) != 0) {
            bt btVar2 = bvVar.f11031d;
            if (btVar2 == null) {
                btVar2 = bt.f11013a;
            }
            strG2 = g(btVar2);
        } else {
            strG2 = null;
        }
        akVarB.g("snappedRoad", strG2);
        if ((bvVar.f11029b & 4) != 0) {
            bt btVar3 = bvVar.f11032e;
            if (btVar3 == null) {
                btVar3 = bt.f11013a;
            }
            strG3 = g(btVar3);
        } else {
            strG3 = null;
        }
        akVarB.g("likeliest", strG3);
        if ((bvVar.f11029b & 8) != 0) {
            bt btVar4 = bvVar.f11033f;
            if (btVar4 == null) {
                btVar4 = bt.f11013a;
            }
            strG4 = g(btVar4);
        } else {
            strG4 = null;
        }
        akVarB.g("likeliestRoad", strG4);
        ak akVarB2 = akVarB.b("likeliestProbability", (bvVar.f11029b & 16) != 0 ? bvVar.f11034g : Float.NaN);
        if ((bvVar.f11029b & 32) != 0) {
            bt btVar5 = bvVar.f11035h;
            if (btVar5 == null) {
                btVar5 = bt.f11013a;
            }
            strG5 = g(btVar5);
        } else {
            strG5 = null;
        }
        akVarB2.g("projected", strG5);
        if ((bvVar.f11029b & 64) != 0) {
            bt btVar6 = bvVar.f11036i;
            if (btVar6 == null) {
                btVar6 = bt.f11013a;
            }
            strG6 = g(btVar6);
        }
        akVarB2.g("projectedRoad", strG6);
        return akVarB2.c("routeMatchingCount", bvVar.f11037j).toString();
    }

    private static String g(bt btVar) {
        return al.b(btVar).d("polyline_id", btVar.f11015b).d("seg_addr", btVar.f11016c).d("owner_addr", btVar.f11017d).c("owner_use_count", btVar.f11018e).c("map", btVar.f11019f).e("patched", btVar.f11020g).e("curved", btVar.f11021h).c("sx", btVar.f11022i).c("sy", btVar.f11023j).c("ex", btVar.f11024k).c("ey", btVar.f11025l).toString();
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        f fVar = new f("segment-debug");
        bv bvVar = this.f23024a;
        fVar.n("info", bvVar == null ? BuildConfig.TRAVIS : d(bvVar));
        return fVar;
    }

    public final String toString() {
        ak akVarB = al.b(this);
        bv bvVar = this.f23024a;
        akVarB.g("info", bvVar == null ? BuildConfig.TRAVIS : d(bvVar));
        return akVarB.toString();
    }
}
