package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.aco.hw;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.im;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21685a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f21686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f21687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f21688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bs.bd f21689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.bs.bg f21690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f21693i;

    public az(com.google.android.libraries.navigation.internal.bs.bd bdVar, com.google.android.libraries.navigation.internal.gk.d dVar) {
        int i7 = er.f39868d;
        this.f21686b = lr.f40142a;
        this.f21687c = new HashMap();
        this.f21691g = false;
        this.f21692h = false;
        this.f21693i = new ArrayList();
        this.f21689e = bdVar;
        this.f21690f = new com.google.android.libraries.navigation.internal.bs.ad(bdVar);
        this.f21688d = dVar;
    }

    public static float a(List list) {
        if (list.isEmpty()) {
            return 0.0f;
        }
        ax axVar = (ax) go.d(list);
        return axVar.f21679k + axVar.f21682n;
    }

    public static int b(com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        return Integer.MAX_VALUE - (bdVar.f20980h != com.google.android.libraries.navigation.internal.acv.al.TRANSIT ? (int) bdVar.F.c().toSeconds() : bdVar.r());
    }

    public static ay c(com.google.android.libraries.navigation.internal.bs.bn bnVar, int i7, boolean z6) {
        boolean z7;
        int iA;
        em emVar = new em();
        com.google.android.libraries.navigation.internal.bs.bp bpVar = bnVar.f21034b;
        if (bpVar != null) {
            int i8 = cn.f21802a;
            z7 = i7 == -1 || bpVar.f21062b == 0;
            iA = bpVar.j() ? com.google.android.libraries.navigation.internal.hp.c.a(bpVar.h().f14276e, 0) : 0;
            hw hwVar = bpVar.f21061a.f14125g;
            if (hwVar == null) {
                hwVar = hw.f14109a;
            }
            ig igVar = hwVar.f14111b;
            if (igVar == null) {
                igVar = ig.f14151a;
            }
            im imVar = igVar.f14160i;
            if (imVar == null) {
                imVar = im.f14181a;
            }
            if (imVar.f14183b.size() > 0) {
                emVar.j(imVar.f14183b);
            }
        } else {
            z7 = true;
            iA = 0;
        }
        return (z6 && bnVar.J) ? new d(new bb(bnVar.f21043k, iA, z7), f(bnVar), emVar.g(), true) : new d(new bb(bnVar.f21043k, iA, z7), f(bnVar), emVar.g(), false);
    }

    public static er d(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = zVar;
        int i7 = zVar3.f3783a;
        int i8 = zVar2.f3783a;
        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = i7 > i8 ? zVar2 : zVar3;
        double d7 = zVar4.f3783a;
        if (i7 <= i8) {
            zVar3 = zVar2;
        }
        double d8 = zVar3.f3783a;
        double d9 = zVar4.f3784b;
        double d10 = zVar3.f3784b;
        if (d7 == d8 && d9 == d10) {
            int i9 = er.f39868d;
            return lr.f40142a;
        }
        double dHypot = Math.hypot(d7 - d8, d9 - d10);
        double d11 = (d8 - d7) / dHypot;
        double dSqrt = (Math.sqrt(3.0d) * dHypot) / 4.0d;
        com.google.android.libraries.geo.mapcore.api.model.z zVar5 = new com.google.android.libraries.geo.mapcore.api.model.z((int) Math.round(((d7 + d8) / 2.0d) + ((-((d10 - d9) / dHypot)) * dSqrt)), (int) Math.round(((d9 + d10) / 2.0d) + (d11 * dSqrt)));
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(zVar4);
        for (int i10 = 1; i10 < 10; i10++) {
            com.google.android.libraries.geo.mapcore.api.model.z zVar6 = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
            if (com.google.android.libraries.geo.mapcore.api.model.ao.a(zVar4.f3783a, zVar4.f3784b, zVar5.f3783a, zVar5.f3784b, zVar3.f3783a, zVar3.f3784b, (((double) i10) / 10.0d) * dHypot, zVar6) > 0.0d) {
                zVar6.U(zVar3);
            }
            arrayList.add(zVar6);
        }
        arrayList.add(zVar3);
        if (i7 > i8) {
            Collections.reverse(arrayList);
        }
        return er.o(arrayList);
    }

    public static boolean e(boolean z6, com.google.android.libraries.navigation.internal.abd.bh bhVar) {
        return (z6 || bhVar == null || !bhVar.f10004k) ? false : true;
    }

    private static com.google.android.libraries.navigation.internal.acv.al f(com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        id idVarG;
        id idVar = bnVar.f21033a;
        if (idVar != null) {
            com.google.android.libraries.navigation.internal.acv.al alVarB = com.google.android.libraries.navigation.internal.acv.al.b(idVar.f14138c);
            return alVarB == null ? com.google.android.libraries.navigation.internal.acv.al.DRIVE : alVarB;
        }
        com.google.android.libraries.navigation.internal.bs.bp bpVar = bnVar.f21034b;
        if (bpVar == null || (idVarG = bpVar.g()) == null) {
            return com.google.android.libraries.navigation.internal.acv.al.WALK;
        }
        if ((idVarG.f14137b & 1) == 0) {
            return com.google.android.libraries.navigation.internal.acv.al.WALK;
        }
        com.google.android.libraries.navigation.internal.acv.al alVarB2 = com.google.android.libraries.navigation.internal.acv.al.b(idVarG.f14138c);
        return alVarB2 == null ? com.google.android.libraries.navigation.internal.acv.al.DRIVE : alVarB2;
    }
}
