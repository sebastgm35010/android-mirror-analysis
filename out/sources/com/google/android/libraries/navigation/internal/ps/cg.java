package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ef;
import com.google.android.libraries.navigation.internal.ace.jj;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public er f32617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f32618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ef f32619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.adh.x f32620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public jj f32621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f32622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public er f32623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.bu[] f32624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f32625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.az f32627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ez f32628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final by f32629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dv.s f32630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private er f32631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f32632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acg.an f32633q;

    public cg(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, by byVar) {
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        this.f32617a = erVar;
        this.f32631o = erVar;
        this.f32632p = -1;
        this.f32619c = ef.f11890a;
        this.f32620d = null;
        this.f32633q = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE;
        this.f32623g = erVar;
        this.f32625i = bp.f32572d;
        this.f32626j = 0;
        this.f32627k = com.google.android.libraries.geo.mapcore.api.model.az.UNKNOWN;
        this.f32628l = lw.f40155b;
        this.f32630n = sVar;
        this.f32633q = anVar;
        this.f32629m = byVar;
    }

    public final cj a() {
        er erVarO;
        com.google.android.libraries.navigation.internal.ya.ca.a(this.f32633q != null);
        com.google.android.libraries.navigation.internal.acg.an anVar = this.f32633q;
        er erVar = this.f32617a;
        er erVar2 = this.f32631o;
        int i7 = this.f32632p;
        List arrayList = this.f32618b;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        ef efVar = this.f32619c;
        jj jjVar = this.f32621e;
        List list2 = this.f32622f;
        if (list2 == null) {
            int i8 = er.f39868d;
            erVarO = lr.f40142a;
        } else {
            erVarO = er.o(list2);
        }
        er erVar3 = erVarO;
        er erVar4 = this.f32623g;
        com.google.android.libraries.navigation.internal.ace.bu[] buVarArr = this.f32624h;
        return new cj(this.f32629m, this.f32630n, anVar, erVar, erVar2, i7, list, efVar, null, jjVar, erVar3, erVar4, buVarArr == null ? new com.google.android.libraries.navigation.internal.ace.bu[0] : buVarArr, this.f32625i, this.f32626j, this.f32627k, this.f32628l);
    }

    public cg(cj cjVar, com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, bx bxVar) {
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        this.f32617a = erVar;
        this.f32631o = erVar;
        this.f32632p = -1;
        this.f32619c = ef.f11890a;
        this.f32620d = null;
        this.f32633q = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE;
        this.f32623g = erVar;
        this.f32625i = bp.f32572d;
        this.f32626j = 0;
        this.f32627k = com.google.android.libraries.geo.mapcore.api.model.az.UNKNOWN;
        this.f32628l = lw.f40155b;
        by byVar = cjVar.f32639b;
        this.f32629m = new by(bxVar, byVar.f32596b, byVar.f32597c, byVar.f32599e, byVar.f32600f);
        this.f32630n = sVar;
        this.f32633q = anVar;
        this.f32617a = cjVar.f32640c;
        this.f32631o = cjVar.f32641d;
        this.f32632p = cjVar.f32642e;
        this.f32618b = cjVar.f32643f;
        this.f32622f = cjVar.f32647j;
        this.f32623g = cjVar.f32648k;
        this.f32625i = cjVar.f32655r;
        this.f32626j = cjVar.f32654q;
        this.f32619c = cjVar.f32644g;
        this.f32620d = null;
        this.f32621e = cjVar.f32646i;
        this.f32627k = cjVar.f32651n;
    }
}
