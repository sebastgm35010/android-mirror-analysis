package com.google.android.libraries.navigation.internal.ps;

import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bg[] f32530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ak f32532c;

    public bj(com.google.android.libraries.geo.mapcore.api.model.ak akVar) {
        int i7;
        this.f32532c = akVar;
        int iE = akVar.e();
        int i8 = iE + 7;
        this.f32531b = 1;
        int i9 = 1;
        while (true) {
            i7 = i8 >> 3;
            if (i9 >= i7) {
                break;
            }
            this.f32531b++;
            i9 += i9;
        }
        this.f32530a = new bg[d(this.f32531b - 1) + i7];
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        int iD = d(this.f32531b - 1) - 1;
        for (int i10 = 0; i10 < iE; i10++) {
            akVar.t(i10, zVar);
            if (i10 > 0) {
                this.f32530a[iD].a(zVar.f3783a, zVar.f3784b);
            }
            if ((i10 & 7) == 0) {
                iD++;
                this.f32530a[iD] = new bg(zVar);
            }
        }
        for (int i11 = this.f32531b - 2; i11 >= 0; i11--) {
            int i12 = i11 + 1;
            for (int iD2 = d(i11); iD2 < d(i12) && h(c(iD2)); iD2++) {
                bg[] bgVarArr = this.f32530a;
                bgVarArr[iD2] = new bg(bgVarArr[c(iD2)]);
                if (!h(e(iD2))) {
                    break;
                }
                bg[] bgVarArr2 = this.f32530a;
                bg bgVar = bgVarArr2[iD2];
                bg bgVar2 = bgVarArr2[e(iD2)];
                bgVar.a(bgVar2.f32515a, bgVar2.f32516b);
                bgVar.a(bgVar2.f32517c, bgVar2.f32518d);
            }
        }
    }

    public static int c(int i7) {
        return i7 + i7 + 1;
    }

    public static int d(int i7) {
        return (1 << i7) - 1;
    }

    public static int e(int i7) {
        return i7 + i7 + 2;
    }

    public static void g(PriorityQueue priorityQueue, com.google.android.libraries.geo.mapcore.api.model.z zVar, double d7, int i7, int i8) {
        bf bfVar;
        if (priorityQueue.size() < i8) {
            bfVar = new bf();
        } else {
            bf bfVar2 = (bf) priorityQueue.peek();
            com.google.android.libraries.navigation.internal.ya.ar.q(bfVar2);
            if (bfVar2.f32513b <= d7) {
                return;
            }
            bfVar = (bf) priorityQueue.poll();
            com.google.android.libraries.navigation.internal.ya.ar.q(bfVar);
        }
        bfVar.f32512a.U(zVar);
        bfVar.f32513b = d7;
        bfVar.f32514c = i7;
        priorityQueue.offer(bfVar);
    }

    public final int a(int i7) {
        return d(this.f32531b - 1);
    }

    public final int b(int i7) {
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(Integer.highestOneBit(i7 + 1));
        return (i7 - d(iNumberOfTrailingZeros)) << (((this.f32531b + 3) - iNumberOfTrailingZeros) - 1);
    }

    public final com.google.android.libraries.geo.mapcore.api.model.an f(com.google.android.libraries.geo.mapcore.api.model.z zVar, double d7, int i7) {
        bi biVar = new bi(this, com.google.android.libraries.geo.mapcore.api.model.ap.h(zVar, (int) (d7 + 1.0d)), 0, i7);
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = new com.google.android.libraries.geo.mapcore.api.model.z();
        bf bfVar = new bf();
        int i8 = -2;
        while (biVar.hasNext()) {
            int iIntValue = biVar.next().intValue();
            this.f32532c.t(iIntValue, zVar2);
            if (iIntValue - i8 > 1) {
                this.f32532c.t(iIntValue, zVar4);
                if (!biVar.hasNext()) {
                    double dH = zVar.h(zVar2);
                    if (dH > d7 || dH >= bfVar.f32513b) {
                        break;
                        break;
                    }
                    bfVar.f32512a.U(zVar2);
                    bfVar.f32513b = dH;
                    bfVar.f32514c = iIntValue;
                    break;
                }
            } else {
                double dJ = com.google.android.libraries.geo.mapcore.api.model.z.j(zVar4, zVar2, zVar, zVar3);
                if (dJ <= d7 && dJ < bfVar.f32513b) {
                    bfVar.f32512a.U(zVar3);
                    bfVar.f32513b = dJ;
                    if (true == zVar3.equals(zVar2)) {
                        i8 = iIntValue;
                    }
                    bfVar.f32514c = i8;
                }
                zVar4.U(zVar2);
            }
            i8 = iIntValue;
        }
        if (bfVar.f32514c >= 0) {
            return bfVar.a(this.f32532c, i7, zVar4, zVar2);
        }
        return null;
    }

    public final boolean h(int i7) {
        bg[] bgVarArr = this.f32530a;
        return i7 < bgVarArr.length && bgVarArr[i7] != null;
    }
}
