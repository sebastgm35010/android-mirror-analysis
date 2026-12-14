package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.afb.dg;
import com.google.android.libraries.navigation.internal.afb.ea;
import com.google.android.libraries.navigation.internal.afb.fy;
import com.google.android.libraries.navigation.internal.afb.he;
import com.google.android.libraries.navigation.internal.afb.hg;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f22735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final he f22736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afb.as f22737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ea f22738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final er f22739e;

    static {
        fy fyVar = new fy();
        com.google.android.libraries.navigation.internal.afb.ai aiVar = new com.google.android.libraries.navigation.internal.afb.ai();
        dg dgVar = new dg();
        int i7 = er.f39868d;
        f22735a = new w(fyVar, aiVar, dgVar, lr.f40142a);
    }

    public w(he heVar, com.google.android.libraries.navigation.internal.afb.as asVar, ea eaVar, List list) {
        this.f22736b = new hg(new fy(heVar));
        com.google.android.libraries.navigation.internal.afb.ai aiVar = new com.google.android.libraries.navigation.internal.afb.ai(asVar);
        this.f22737c = aiVar;
        aiVar.f19288a = Double.NaN;
        this.f22738d = new dg(eaVar);
        this.f22739e = er.o(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final double a() {
        er erVar = this.f22739e;
        int size = erVar.size();
        double dB = 0.0d;
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) erVar.get(i7);
            if (bVar.f22643g) {
                dB += (double) bVar.b();
            }
        }
        return dB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final double b(long j7, double d7, double d8) {
        double dA;
        er erVar = this.f22739e;
        int size = erVar.size();
        double d9 = 0.0d;
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) erVar.get(i7);
            if (bVar.f22640d.e(j7)) {
                double dT = bVar.f22640d.t(j7);
                dA = bVar.a(d7 - dT, d8 - dT);
            } else {
                dA = 0.0d;
            }
            d9 += dA;
        }
        return d9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final double c(long j7) {
        er erVar = this.f22739e;
        int size = erVar.size();
        double dB = 0.0d;
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) erVar.get(i7);
            if (bVar.c().e(j7)) {
                dB += (double) bVar.b();
            }
        }
        return dB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final double d() {
        er erVar = this.f22739e;
        int size = erVar.size();
        double dB = 0.0d;
        for (int i7 = 0; i7 < size; i7++) {
            dB += (double) ((b) erVar.get(i7)).b();
        }
        return dB;
    }

    public final double e(long j7) {
        return this.f22737c.t(j7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f22736b, wVar.f22736b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f22737c, wVar.f22737c) && com.google.android.libraries.navigation.internal.ya.am.a(this.f22738d, wVar.f22738d) && com.google.android.libraries.navigation.internal.ya.am.a(this.f22739e, wVar.f22739e);
    }

    public final String f() {
        com.google.android.libraries.navigation.internal.ya.ak akVarA = com.google.android.libraries.navigation.internal.ya.al.b(this).a("totalProb", d());
        akVarA.g("matchedRouteIds", this.f22736b);
        akVarA.g("modalDist", this.f22737c);
        ArrayList arrayList = new ArrayList(this.f22739e);
        Collections.sort(arrayList, new Comparator() { // from class: com.google.android.libraries.navigation.internal.di.u
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Float.compare(((b) obj2).b(), ((b) obj).b());
            }
        });
        ArrayList<b> arrayList2 = new ArrayList();
        int size = arrayList.size();
        float fB = 0.0f;
        int i7 = 0;
        while (i7 < size) {
            b bVar = (b) arrayList.get(i7);
            arrayList2.add(bVar);
            fB += bVar.b();
            i7++;
            if (fB > 0.98d) {
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (b bVar2 : arrayList2) {
            sb.append(bVar2.d());
            if (!bVar2.equals(go.d(arrayList2))) {
                sb.append(SearchAddress.SEPARATOR);
            }
        }
        sb.append("]");
        akVarA.g("contents", sb.toString());
        return akVarA.toString();
    }

    public final boolean g(long j7) {
        return this.f22736b.e(j7);
    }

    public final int hashCode() {
        ea eaVar = this.f22738d;
        return ((eaVar.hashCode() ^ this.f22739e.hashCode()) ^ this.f22737c.hashCode()) ^ this.f22736b.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarA = com.google.android.libraries.navigation.internal.ya.al.b(this).a("totalProbability", d());
        akVarA.g("matchedRouteIds", this.f22736b);
        akVarA.g("modalDistanceAlongRouteMeters", this.f22737c);
        akVarA.g("OnSegment", this.f22739e.toString());
        return akVarA.toString();
    }
}
