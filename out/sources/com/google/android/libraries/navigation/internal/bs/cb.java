package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.cl;
import com.google.android.libraries.navigation.internal.aco.cm;
import com.google.android.libraries.navigation.internal.aco.da;
import com.google.android.libraries.navigation.internal.aco.fw;
import com.google.android.libraries.navigation.internal.aco.gh;
import com.google.android.libraries.navigation.internal.aco.hz;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.kg;
import com.google.android.libraries.navigation.internal.aco.ki;
import com.google.android.libraries.navigation.internal.aco.kk;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg f21096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final as[] f21097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bi f21098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f21099d;

    public cb(kg kgVar, boolean z6) {
        id idVar;
        ez ezVarJ;
        this.f21096a = kgVar;
        this.f21099d = z6;
        this.f21097b = new as[kgVar.f14347h.size()];
        int i7 = 0;
        while (true) {
            as[] asVarArr = this.f21097b;
            if (i7 >= asVarArr.length) {
                break;
            }
            asVarArr[i7] = new as((gh) kgVar.f14347h.get(i7));
            i7++;
        }
        if (kgVar.f14347h.size() > 1) {
            idVar = ((gh) kgVar.f14347h.get(0)).f13941c;
            if (idVar == null) {
                idVar = id.f14135a;
            }
        } else {
            idVar = kgVar.f14346g;
            if (idVar == null) {
                idVar = id.f14135a;
            }
        }
        cm cmVar = idVar.f14144i;
        cmVar = cmVar == null ? cm.f13573a : cmVar;
        com.google.android.libraries.navigation.internal.adh.bz bzVar = cmVar.f13583j;
        com.google.android.libraries.navigation.internal.adh.bz bzVar2 = cmVar.f13584k;
        com.google.android.libraries.navigation.internal.adh.bz<cl> bzVar3 = cmVar.f13585l;
        er erVarO = er.o(bzVar);
        er erVarO2 = er.o(bzVar2);
        HashMap map = new HashMap();
        for (cl clVar : bzVar3) {
            String str = clVar.f13569b;
            if (str.isEmpty()) {
                ezVarJ = lw.f40155b;
            } else if (map.containsKey(str)) {
                ezVarJ = lw.f40155b;
            } else {
                map.put(str, er.o(clVar.f13570c));
            }
            this.f21098c = new m(erVarO, erVarO2, ezVarJ);
        }
        ezVarJ = ez.j(map);
        this.f21098c = new m(erVarO, erVarO2, ezVarJ);
    }

    final int a() {
        return this.f21096a.f14351l;
    }

    public final int b() {
        return this.f21097b.length;
    }

    public final as c(int i7) {
        return this.f21097b[i7];
    }

    public final da d() {
        da daVar = this.f21096a.f14364y;
        return daVar == null ? da.f13610a : daVar;
    }

    public final fw e() {
        fw fwVarB = fw.b(this.f21096a.f14344e);
        return fwVarB == null ? fw.SUMMARY : fwVarB;
    }

    public final id f() {
        id idVar = this.f21096a.f14346g;
        return idVar == null ? id.f14135a : idVar;
    }

    public final ig g() {
        ig igVar = this.f21096a.f14348i;
        return igVar == null ? ig.f14151a : igVar;
    }

    public final String h() {
        return this.f21096a.A;
    }

    public final String i() {
        String[] strArr = new String[this.f21097b.length];
        int i7 = 0;
        while (true) {
            as[] asVarArr = this.f21097b;
            if (i7 >= asVarArr.length) {
                com.google.android.libraries.navigation.internal.ya.ak akVarE = com.google.android.libraries.navigation.internal.ya.al.b(this).e("isOfflineRoute", this.f21099d);
                akVarE.g("paths", strArr);
                return akVarE.toString();
            }
            as asVar = asVarArr[i7];
            com.google.android.libraries.navigation.internal.ya.ak akVarC = com.google.android.libraries.navigation.internal.ya.al.b(asVar).c("#stepGroups", asVar.a());
            int size = 0;
            for (int i8 = 0; i8 < asVar.f20928a.f13943e.size(); i8++) {
                size += ((hz) asVar.f20928a.f13943e.get(i8)).f14122d.size();
            }
            strArr[i7] = akVarC.c("#steps", size).toString();
            i7++;
        }
    }

    final boolean j() {
        return (this.f21096a.f14341b & 512) != 0;
    }

    public final boolean k(int i7) {
        Iterator it = this.f21096a.f14362w.iterator();
        while (it.hasNext()) {
            int iA = ki.a(((kk) it.next()).f14372b);
            if (iA == 0) {
                iA = ki.f14367a;
            }
            if (iA == i7) {
                return true;
            }
        }
        return false;
    }
}
