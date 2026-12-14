package com.google.android.libraries.navigation.internal.aat;

import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aeg.be;
import com.google.android.libraries.navigation.internal.aeg.bh;
import com.google.android.libraries.navigation.internal.aeg.bi;
import com.google.android.libraries.navigation.internal.aeg.bk;
import com.google.android.libraries.navigation.internal.aeg.bt;
import com.google.android.libraries.navigation.internal.aeg.bu;
import com.google.android.libraries.navigation.internal.aeg.bv;
import com.google.android.libraries.navigation.internal.aeg.bw;
import com.google.android.libraries.navigation.internal.aeg.bx;
import com.google.android.libraries.navigation.internal.aeg.cj;
import com.google.android.libraries.navigation.internal.aeg.ck;
import com.google.android.libraries.navigation.internal.aeg.cl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8318a = "l";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f8319b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.aeg.n f8320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bi f8321d;

    static {
        com.google.android.libraries.navigation.internal.aeg.k kVar = (com.google.android.libraries.navigation.internal.aeg.k) com.google.android.libraries.navigation.internal.aeg.n.f18059a.q();
        com.google.android.libraries.navigation.internal.aeg.m mVar = com.google.android.libraries.navigation.internal.aeg.m.CJPEG;
        if (!kVar.f15117b.G()) {
            kVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.n nVar = (com.google.android.libraries.navigation.internal.aeg.n) kVar.f15117b;
        mVar.getClass();
        bq bqVar = nVar.f18065f;
        if (!bqVar.c()) {
            nVar.f18065f = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
        }
        nVar.f18065f.h(mVar.f18058e);
        f8320c = (com.google.android.libraries.navigation.internal.aeg.n) kVar.v();
        bh bhVar = (bh) bi.f17812a.q();
        if (!bhVar.f15117b.G()) {
            bhVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = bhVar.f15117b;
        bi biVar2 = (bi) biVar;
        biVar2.f17814b |= 2;
        biVar2.f17816d = true;
        if (!biVar.G()) {
            bhVar.x();
        }
        bi biVar3 = (bi) bhVar.f15117b;
        biVar3.f17814b |= 4;
        biVar3.f17817e = true;
        f8321d = (bi) bhVar.v();
    }

    private l() {
    }

    @NonNull
    public final be a(int i7, int i8, int i9) {
        bt btVar = (bt) bw.f17850a.q();
        bu buVar = (bu) bv.f17843a.q();
        if (!buVar.f15117b.G()) {
            buVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = buVar.f15117b;
        bv bvVar = (bv) biVar;
        bvVar.f17845b |= 1;
        bvVar.f17846c = i7;
        if (!biVar.G()) {
            buVar.x();
        }
        bv bvVar2 = (bv) buVar.f15117b;
        bvVar2.f17845b |= 2;
        bvVar2.f17847d = i8;
        if (!btVar.f15117b.G()) {
            btVar.x();
        }
        bw bwVar = (bw) btVar.f15117b;
        bv bvVar3 = (bv) buVar.v();
        bvVar3.getClass();
        bz bzVar = bwVar.f17856f;
        if (!bzVar.c()) {
            bwVar.f17856f = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
        }
        bwVar.f17856f.add(bvVar3);
        if (!btVar.f15117b.G()) {
            btVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = btVar.f15117b;
        bw bwVar2 = (bw) biVar2;
        bwVar2.f17852b |= 4;
        bwVar2.f17855e = i9;
        com.google.android.libraries.navigation.internal.aeg.n nVar = f8320c;
        if (!biVar2.G()) {
            btVar.x();
        }
        bw bwVar3 = (bw) btVar.f15117b;
        nVar.getClass();
        bwVar3.f17853c = nVar;
        bwVar3.f17852b |= 1;
        if (!btVar.f15117b.G()) {
            btVar.x();
        }
        bw bwVar4 = (bw) btVar.f15117b;
        bwVar4.f17852b |= 2;
        bwVar4.f17854d = 512;
        bw bwVar5 = (bw) btVar.v();
        be beVar = (be) bx.f17858a.q();
        if (!beVar.f15117b.G()) {
            beVar.x();
        }
        bx bxVar = (bx) beVar.f15117b;
        bwVar5.getClass();
        bxVar.f17868j = bwVar5;
        bxVar.f17860b |= 128;
        if (!beVar.f15117b.G()) {
            beVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = beVar.f15117b;
        bx bxVar2 = (bx) biVar3;
        bxVar2.f17860b |= 4096;
        bxVar2.f17873o = 4;
        if (!biVar3.G()) {
            beVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar4 = beVar.f15117b;
        bx bxVar3 = (bx) biVar4;
        bxVar3.f17860b |= 2048;
        bxVar3.f17872n = true;
        bk bkVar = bk.SPHERICAL;
        if (!biVar4.G()) {
            beVar.x();
        }
        bx bxVar4 = (bx) beVar.f15117b;
        bkVar.getClass();
        bq bqVar = bxVar4.f17874p;
        if (!bqVar.c()) {
            bxVar4.f17874p = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
        }
        bxVar4.f17874p.h(bkVar.f17822c);
        return beVar;
    }

    @NonNull
    public final Map b(@NonNull cl clVar) {
        s.k(clVar, "responseProto");
        HashMap map = new HashMap();
        String str = clVar.f17924c;
        ck ckVar = clVar.f17927f;
        if (ckVar == null) {
            ckVar = ck.f17913a;
        }
        int i7 = ckVar.f17915b;
        for (cj cjVar : ckVar.f17918e) {
            map.put(new com.google.android.libraries.navigation.internal.aar.d(str, cjVar.f17908c, cjVar.f17909d, i7), cjVar.f17911f.B());
        }
        return map;
    }
}
