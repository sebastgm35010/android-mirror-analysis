package com.google.android.libraries.navigation.internal.br;

import android.graphics.Color;
import com.google.android.libraries.geo.mapcore.renderer.ch;
import com.google.android.libraries.geo.mapcore.renderer.cj;
import com.google.android.libraries.navigation.internal.ace.bv;
import com.google.android.libraries.navigation.internal.ace.bw;
import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.fb;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.ace.fh;
import com.google.android.libraries.navigation.internal.ace.fi;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.afa.fc;
import com.google.android.libraries.navigation.internal.ow.dp;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f20862f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f20863g = {6, 10, 14, 20};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f20864h = {2, 3, 5, 8, 14, 20};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f20865i = {0, 4, 8, 16, 18, 21};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.y f20866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.s f20867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.s f20868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.p f20869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.p f20870e;

    public u(com.google.android.libraries.navigation.internal.nu.y yVar, List list, boolean z6) {
        this.f20866a = yVar;
        double[] dArrA = com.google.android.libraries.navigation.internal.nw.h.a(list);
        com.google.android.libraries.navigation.internal.nu.s sVarB = b(yVar, -1, true != z6 ? "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAIAAAACAAQMAAAD58POIAAAAA3NCSVQICAjb4U/gAAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAAAlwSFlzAAAOxAAADsQBlSsOGwAAACVJREFUSIljYAAD+////zAgg1GBUYFRgVGBUYFRgVGBUQFaCQAAAXeckHM1uEMAAAAASUVORK5CYII" : "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAIAAAACAAQMAAAD58POIAAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAACNJREFUSMdjgAD7////QFijAqMCowKjAmQIjIJRMApGASkAAH0w0Xp6ggEqAAAAAElFTkSuQmCC", "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAIAAAACAAQMAAAD58POIAAAAA3NCSVQICAjb4U/gAAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAAAlwSFlzAAAOxAAADsQBlSsOGwAAAJZJREFUSInt0LERwyAMhWH5KCg9AqMwmhmNUTyCSwqflSD7fNIjlzQpXOh1fA0/EMky8056Dg4ODo+Chfn4DvyePocOFc5aLig3TAh0gr3V3iugU3OHpiAhzB02hFVBhPThLWdqQSA9/vljn369GUg2VFItRFsuUA0EGyqpZDfCAbDsALkBpAE2gHkFiBUgDFAAJvL9ay/602YGRMNLmgAAAABJRU5ErkJggg", z6);
        this.f20867b = sVarB;
        com.google.android.libraries.navigation.internal.nu.s sVarB2 = b(yVar, Color.argb(255, 0, 0, 128), true != z6 ? "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAIAAAACAAQMAAAD58POIAAAAA3NCSVQICAjb4U/gAAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAAAlwSFlzAAAOxAAADsQBlSsOGwAAACZJREFUSIljYAAB/gMMDMwfGBBgVGBUYFRgVGBUYFRgVGBUgGYCAPT14QGPN/OFAAAAAElFTkSuQmCC" : "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAIAAAACAAQMAAAD58POIAAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAACVJREFUSMdjAAP+AwwMzB/AzFGBUYFRgVEBcgRGwSgYBaOABAAAhaRyQ5iphr0AAAAASUVORK5CYII=", "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAIAAAACAAQMAAAD58POIAAAAA3NCSVQICAjb4U/gAAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAAAlwSFlzAAAOxAAADsQBlSsOGwAAANpJREFUSInt0b0RgzAMhmFxFC49gkdhNBiNURjBJQUXJV/kH0nucynsgp8HI947iLDiSbRm6mvChAkTfgY7M4D5KbB5SMwH0cJ8e6hTIjNOHYK8vPFVYC3DttPBfhRYXg6Izak9qhsb1FFtfOiQvgHhbhBzPypIVwPZ3ELrfAVS0EML9FC5VqGy2wDmqXIBFSpN0fy57ADbVbmACpUvqFBpYA1I1eW4M6EYYELxCROKiAFMKLpNKFJNKFIHMOVot6Gf1JeDfYDHwXY7SNlBHOByEE4H6+FgoX9fb+/26Kq784CsAAAAAElFTkSuQmCC", z6);
        this.f20868c = sVarB2;
        this.f20869d = a(yVar, dArrA, 1, sVarB);
        this.f20870e = a(yVar, dArrA, 0, sVarB2);
    }

    private static com.google.android.libraries.navigation.internal.nu.p a(com.google.android.libraries.navigation.internal.nu.y yVar, double[] dArr, int i7, com.google.android.libraries.navigation.internal.nu.s sVar) {
        fb fbVar = (fb) fe.f12014a.q();
        com.google.android.libraries.navigation.internal.adh.x xVarB = com.google.android.libraries.navigation.internal.nw.k.b(dArr);
        if (!fbVar.f15117b.G()) {
            fbVar.x();
        }
        bi biVar = fbVar.f15117b;
        fe feVar = (fe) biVar;
        feVar.f12016b |= 1;
        feVar.f12017c = xVarB;
        int length = dArr.length;
        if (!biVar.G()) {
            fbVar.x();
        }
        bi biVar2 = fbVar.f15117b;
        fe feVar2 = (fe) biVar2;
        feVar2.f12016b |= 2;
        feVar2.f12018d = length >> 1;
        int i8 = cz.f11754c;
        if (!biVar2.G()) {
            fbVar.x();
        }
        fe feVar3 = (fe) fbVar.f15117b;
        int i9 = i8 - 1;
        if (i8 == 0) {
            throw null;
        }
        feVar3.f12023i = i9;
        feVar3.f12016b |= 16;
        int iOrdinal = cj.STEP_ARROW_OVERLAY.ordinal();
        if (!fbVar.f15117b.G()) {
            fbVar.x();
        }
        bi biVar3 = fbVar.f15117b;
        fe feVar4 = (fe) biVar3;
        feVar4.f12016b |= 1024;
        feVar4.f12029o = iOrdinal;
        if (!biVar3.G()) {
            fbVar.x();
        }
        fe feVar5 = (fe) fbVar.f15117b;
        feVar5.f12016b |= 2048;
        feVar5.f12030p = i7;
        int iA = sVar.a();
        if (!fbVar.f15117b.G()) {
            fbVar.x();
        }
        fe feVar6 = (fe) fbVar.f15117b;
        feVar6.f12016b |= 256;
        feVar6.f12027m = iA;
        fe feVar7 = (fe) fbVar.v();
        dp dpVar = (dp) yVar.d();
        return dpVar.h(feVar7, jn.WORLD_ENCODING_LAT_LNG_DOUBLE, dpVar.k(feVar7), ch.NAV_POLYLINE, fc.f19260a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.google.android.libraries.navigation.internal.nu.s b(com.google.android.libraries.navigation.internal.nu.y yVar, int i7, String str, String str2, boolean z6) {
        if (z6) {
            com.google.android.libraries.navigation.internal.ya.ar.a(true);
        }
        List<com.google.android.libraries.navigation.internal.bu.e> listB = com.google.android.libraries.navigation.internal.bu.f.b(z6 ? f20864h : f20863g, true != z6 ? 1.0f : 3.6f, z6 ? f20865i : com.google.android.libraries.navigation.internal.bu.f.f21244a);
        bv bvVar = (bv) bw.f11642a.q();
        hy hyVar = (hy) hz.f12260a.q();
        if (!hyVar.f15117b.G()) {
            hyVar.x();
        }
        hz hzVar = (hz) hyVar.f15117b;
        hzVar.f12262b |= 1;
        hzVar.f12263c = i7;
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        bw bwVar = (bw) bvVar.f15117b;
        bwVar.f11644b |= 1;
        bwVar.f11645c = str;
        if (!hyVar.f15117b.G()) {
            hyVar.x();
        }
        hz hzVar2 = (hz) hyVar.f15117b;
        bw bwVar2 = (bw) bvVar.v();
        bwVar2.getClass();
        hzVar2.f12271k = bwVar2;
        hzVar2.f12262b |= 1024;
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        bw bwVar3 = (bw) bvVar.f15117b;
        bwVar3.f11644b |= 1;
        bwVar3.f11645c = str2;
        if (!hyVar.f15117b.G()) {
            hyVar.x();
        }
        hz hzVar3 = (hz) hyVar.f15117b;
        bw bwVar4 = (bw) bvVar.v();
        bwVar4.getClass();
        hzVar3.f12272l = bwVar4;
        hzVar3.f12262b |= 2048;
        er erVarQ = er.q(hyVar);
        cj cjVar = cj.STEP_ARROW_OVERLAY;
        fv fvVar = (fv) fy.f12099a.q();
        for (com.google.android.libraries.navigation.internal.bu.e eVar : listB) {
            fh fhVar = (fh) fi.f12037a.q();
            nk it = erVarQ.iterator();
            while (it.hasNext()) {
                hy hyVar2 = (hy) it.next();
                int iA = eVar.a() * 8;
                if (!hyVar2.f15117b.G()) {
                    hyVar2.x();
                }
                hz hzVar4 = (hz) hyVar2.f15117b;
                hzVar4.f12262b |= 8;
                hzVar4.f12265e = iA;
                fhVar.c(hyVar2);
            }
            int i8 = cjVar.f4784k;
            if (!fhVar.f15117b.G()) {
                fhVar.x();
            }
            fi fiVar = (fi) fhVar.f15117b;
            fiVar.f12039b |= 4;
            fiVar.f12044g = i8;
            da daVar = (da) db.f11764a.q();
            int iB = eVar.b();
            if (!daVar.f15117b.G()) {
                daVar.x();
            }
            bi biVar = daVar.f15117b;
            db dbVar = (db) biVar;
            dbVar.f11766b |= 1;
            dbVar.f11767c = iB;
            if (!biVar.G()) {
                daVar.x();
            }
            db dbVar2 = (db) daVar.f15117b;
            fi fiVar2 = (fi) fhVar.v();
            fiVar2.getClass();
            dbVar2.f11770f = fiVar2;
            dbVar2.f11766b |= 8;
            fvVar.c(daVar);
        }
        return yVar.e().a((fy) fvVar.v());
    }
}
