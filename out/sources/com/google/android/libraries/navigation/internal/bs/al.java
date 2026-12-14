package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.gt;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lc;
import com.google.android.libraries.navigation.internal.yc.lk;
import com.google.android.libraries.navigation.internal.yc.lz;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile ah[] f20920a;

    public al(ah[] ahVarArr) {
        this.f20920a = ahVarArr;
    }

    public static al c(bn[] bnVarArr) {
        int length;
        int length2 = bnVarArr.length;
        if (length2 == 0) {
            return null;
        }
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i7 = 0;
        int i8 = 0;
        while (true) {
            length = bnVarArr.length;
            if (i7 >= length) {
                break;
            }
            i8 += bnVarArr[i7].f21044l;
            iArr[i7] = i8;
            i7++;
        }
        int i9 = 0;
        for (int i10 = length - 1; i10 >= 0; i10--) {
            iArr2[i10] = i9;
            i9 += bnVarArr[i10].f21046n;
        }
        ah[] ahVarArr = new ah[bnVarArr.length];
        for (int i11 = 0; i11 < bnVarArr.length; i11++) {
            ahVarArr[i11] = new ah(iArr[i11], iArr2[i11], false);
        }
        return new al(ahVarArr);
    }

    public static ah[] d(ig igVar, int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.a(igVar.f14154c.size() >= 2);
        com.google.android.libraries.navigation.internal.adh.bz bzVar = igVar.f14154c;
        long j7 = ((gt) bzVar.get(0)).f14003d;
        int size = bzVar.size();
        int i8 = j7 > 0 ? 1 : 0;
        ah[] ahVarArr = new ah[size + i8];
        long j8 = ((gt) go.d(bzVar)).f14003d;
        if (i8 > 0) {
            ahVarArr[0] = new ah(i7, (int) j8, true);
        }
        for (int i9 = 0; i9 < bzVar.size(); i9++) {
            ahVarArr[i9 + i8] = new ah(((gt) bzVar.get(i9)).f14002c, (int) (j8 - ((gt) bzVar.get(i9)).f14003d), true);
        }
        return ahVarArr;
    }

    private final double e(final ak akVar, double d7, ak akVar2) {
        lk lkVar = lc.f40119a;
        if (!akVar.f20918c) {
            lkVar = lz.f40168a;
        }
        int i7 = (int) d7;
        int iBinarySearch = Arrays.binarySearch(this.f20920a, new ah(i7, i7, false), new com.google.android.libraries.navigation.internal.yc.ba(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bs.ag
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return Double.valueOf(akVar.a((ah) obj));
            }
        }, lkVar));
        if (iBinarySearch >= 0) {
            ah ahVar = this.f20920a[iBinarySearch];
            if (akVar.a(ahVar) == d7) {
                return akVar2.a(ahVar);
            }
            do {
                iBinarySearch++;
                if (iBinarySearch >= this.f20920a.length) {
                    break;
                }
            } while (lkVar.compare(Double.valueOf(akVar.a(this.f20920a[iBinarySearch])), Double.valueOf(d7)) < 0);
            iBinarySearch = (-iBinarySearch) - 1;
        }
        if (iBinarySearch == -1) {
            return akVar2.a(this.f20920a[0]);
        }
        int i8 = -(iBinarySearch + 1);
        int i9 = i8 - 1;
        if (i9 >= this.f20920a.length - 1) {
            return akVar2.a(this.f20920a[this.f20920a.length - 1]);
        }
        double dA = akVar.a(this.f20920a[i9]);
        double dA2 = akVar.a(this.f20920a[i8]);
        double d8 = dA == dA2 ? 0.0d : (d7 - dA) / (dA2 - dA);
        double dA3 = akVar2.a(this.f20920a[i9]);
        return dA3 + (d8 * (akVar2.a(this.f20920a[i8]) - dA3));
    }

    public final double a(double d7) {
        return e(ak.DISTANCE_FROM_START_METERS, d7, ak.ETA_SECONDS);
    }

    public final double b(int i7) {
        return e(ak.ETA_SECONDS, i7, ak.DISTANCE_FROM_START_METERS);
    }
}
