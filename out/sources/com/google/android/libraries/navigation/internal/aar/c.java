package com.google.android.libraries.navigation.internal.aar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.q;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aeg.am;
import com.google.android.libraries.navigation.internal.aeg.an;
import com.google.android.libraries.navigation.internal.aeg.aq;
import com.google.android.libraries.navigation.internal.aeg.ay;
import com.google.android.libraries.navigation.internal.aeg.bc;
import com.google.android.libraries.navigation.internal.aeg.bd;
import com.google.android.libraries.navigation.internal.aeg.z;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8195a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f8197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LatLng f8198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f8199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f8201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f8202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f8203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final er f8204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Float f8205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Float f8206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final er f8207m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final er f8208n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f8209o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Boolean f8210p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Boolean f8211q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Integer f8212r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Integer f8213s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final n f8214t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aas.a f8215u;

    private c() {
        this.f8196b = null;
        this.f8209o = null;
        this.f8197c = null;
        this.f8210p = null;
        this.f8211q = null;
        this.f8198d = null;
        this.f8199e = null;
        this.f8200f = null;
        this.f8201g = null;
        this.f8212r = null;
        this.f8202h = null;
        this.f8203i = null;
        this.f8213s = null;
        this.f8204j = null;
        this.f8205k = null;
        this.f8206l = null;
        this.f8214t = null;
        this.f8207m = null;
        this.f8208n = null;
        this.f8215u = null;
    }

    public final int a() {
        s.d(!i(), "NULL_TARGET");
        return this.f8212r.intValue();
    }

    public final int b() {
        s.d(!i(), "NULL_TARGET");
        return this.f8213s.intValue();
    }

    public final int c() {
        s.d(!i(), "NULL_TARGET");
        return this.f8203i.intValue();
    }

    public final int d() {
        s.d(!i(), "NULL_TARGET");
        return this.f8202h.intValue();
    }

    @NonNull
    public final StreetViewPanoramaLocation e() {
        s.d(!i(), "NULL_TARGET");
        return new StreetViewPanoramaLocation((StreetViewPanoramaLink[]) this.f8207m.toArray(new StreetViewPanoramaLink[0]), this.f8198d, this.f8196b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return r.a(this.f8196b, ((c) obj).f8196b);
        }
        return false;
    }

    @NonNull
    public final n f() {
        s.d(!i(), "NULL_TARGET");
        return this.f8214t;
    }

    @NonNull
    public final com.google.android.libraries.navigation.internal.aas.a g() {
        s.d(!i(), "NULL_TARGET");
        return this.f8215u;
    }

    public final boolean h() {
        s.d(!i(), "NULL_TARGET");
        return this.f8211q.booleanValue();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8196b});
    }

    public final boolean i() {
        return this == f8195a;
    }

    public final String toString() {
        if (i()) {
            return "StreetViewPanoTarget[NULL]";
        }
        aj ajVarF = aj.f(this);
        ajVarF.g("imageKey", null);
        ajVarF.g("panoId", this.f8196b);
        ajVarF.g("protoPanoId", this.f8209o);
        ajVarF.g("isDisabled", this.f8210p);
        ajVarF.g("isIndoor", this.f8211q);
        ajVarF.g("latLng", this.f8198d);
        ajVarF.g("copyrightStr", this.f8200f);
        ajVarF.g("originalImageWidthPx", this.f8201g);
        ajVarF.g("originalImageHeightPx", this.f8212r);
        ajVarF.g("tileWidthPx", this.f8202h);
        ajVarF.g("tileHeightPx", this.f8203i);
        ajVarF.g("originalImageMaxTileZoom", this.f8213s);
        ajVarF.g("minTiltVisibleDeg", this.f8205k);
        ajVarF.g("maxTiltVisibleDeg", this.f8206l);
        ajVarF.g("worldSceneOrientation", this.f8214t);
        ajVarF.g("links", this.f8207m);
        ajVarF.g("roadLabels", this.f8208n);
        ajVarF.g("zoomedImageWidthHeightPx", this.f8204j);
        ajVarF.g("depthMap", this.f8215u);
        return ajVarF.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@Nullable String str, @NonNull bd bdVar, @NonNull com.google.android.libraries.navigation.internal.aas.a aVar) {
        int i7;
        int i8;
        s.k(aVar, "DepthMap");
        aq aqVar = bdVar.f17797c;
        aqVar = aqVar == null ? aq.f17734a : aqVar;
        ay ayVar = bdVar.f17798d;
        ayVar = ayVar == null ? ay.f17773a : ayVar;
        an anVar = bdVar.f17799e;
        anVar = anVar == null ? an.f17727a : anVar;
        this.f8196b = str == null ? aqVar.f17744j : str;
        this.f8209o = aqVar.f17744j;
        this.f8210p = Boolean.valueOf(aqVar.f17737c);
        bc bcVarB = bc.b(aqVar.f17753s);
        this.f8211q = Boolean.valueOf(r.a(bcVarB == null ? bc.OUTDOOR : bcVarB, bc.INDOOR));
        z zVar = aqVar.f17746l;
        zVar = zVar == null ? z.f18100a : zVar;
        s.k(zVar, "MapPointProto");
        this.f8198d = new LatLng(com.google.android.libraries.navigation.internal.aau.k.c(zVar.f18103c), com.google.android.libraries.navigation.internal.aau.k.c(zVar.f18104d));
        this.f8199e = Boolean.valueOf((aqVar.f17736b & 1024) != 0);
        this.f8200f = aqVar.f17747m;
        Integer numValueOf = Integer.valueOf(aqVar.f17740f);
        this.f8201g = numValueOf;
        Integer numValueOf2 = Integer.valueOf(aqVar.f17741g);
        this.f8212r = numValueOf2;
        Integer numValueOf3 = Integer.valueOf(aqVar.f17742h);
        this.f8202h = numValueOf3;
        Integer numValueOf4 = Integer.valueOf(aqVar.f17743i);
        this.f8203i = numValueOf4;
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        int iIntValue3 = numValueOf3.intValue();
        int iIntValue4 = numValueOf4.intValue();
        s.b(iIntValue > 0, "panoramaWidthPx = %s", numValueOf);
        s.b(iIntValue2 > 0, "panoramaHeightPx = %s", numValueOf2);
        s.b(iIntValue3 > 0, "tileWidthPx = %s", numValueOf3);
        s.b(iIntValue4 > 0, "tileHeightPx = %s", numValueOf4);
        this.f8213s = Integer.valueOf((iIntValue3 < iIntValue || iIntValue4 < iIntValue2) ? Math.max(0, (int) Math.ceil(com.google.android.libraries.navigation.internal.aau.k.k(Math.max(iIntValue / iIntValue3, iIntValue2 / iIntValue4)))) : 0);
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            Integer num = this.f8213s;
            if (i9 > num.intValue()) {
                break;
            }
            int iIntValue5 = num.intValue() - i9;
            arrayList.add(new q(Integer.valueOf(this.f8201g.intValue() >> iIntValue5), Integer.valueOf(this.f8212r.intValue() >> iIntValue5)));
            i9++;
        }
        er erVarO = er.o(arrayList);
        this.f8204j = erVarO;
        q qVar = (q) erVarO.get(0);
        this.f8197c = new e(this.f8196b, 0, 0, 0, ((Integer) qVar.f6118a).intValue(), ((Integer) qVar.f6119b).intValue());
        int i10 = ayVar.f17775b;
        float fC = -90.0f;
        if ((i10 & 64) != 0 && (i8 = ayVar.f17782i) != 0) {
            fC = (float) com.google.android.libraries.navigation.internal.aau.k.c(i8);
        }
        float fC2 = 90.0f;
        if ((i10 & 128) != 0 && (i7 = ayVar.f17783j) != 0) {
            fC2 = (float) com.google.android.libraries.navigation.internal.aau.k.c(i7);
        }
        this.f8205k = Float.valueOf(com.google.android.libraries.navigation.internal.aau.k.j(Math.min(fC, fC2)));
        this.f8206l = Float.valueOf(com.google.android.libraries.navigation.internal.aau.k.j(Math.max(fC, fC2)));
        this.f8214t = new n(this.f8196b, (float) com.google.android.libraries.navigation.internal.aau.k.c(ayVar.f17776c), (float) com.google.android.libraries.navigation.internal.aau.k.b(ayVar.f17777d), com.google.android.libraries.navigation.internal.aau.k.j((float) com.google.android.libraries.navigation.internal.aau.k.c(ayVar.f17778e)));
        bz bzVar = anVar.f17732e;
        b[] bVarArr = new b[bzVar.size()];
        j[] jVarArr = new j[bzVar.size()];
        for (int i11 = 0; i11 < bzVar.size(); i11++) {
            am amVar = (am) bzVar.get(i11);
            String str2 = amVar.f17721d;
            float fB = (float) com.google.android.libraries.navigation.internal.aau.k.b(amVar.f17720c);
            bVarArr[i11] = new b(str2, fB, amVar.f17722e);
            jVarArr[i11] = new j(amVar.f17723f, fB);
        }
        this.f8207m = er.p(bVarArr);
        this.f8208n = er.p(jVarArr);
        this.f8215u = aVar;
    }
}
