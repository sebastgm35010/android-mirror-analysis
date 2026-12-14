package com.google.android.libraries.geo.navcore.ui.header.views;

import com.google.android.libraries.navigation.internal.aco.dp;
import com.google.android.libraries.navigation.internal.aco.dt;
import com.google.android.libraries.navigation.internal.bs.ao;
import com.google.android.libraries.navigation.internal.bs.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.jy;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ez f5478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ao f5479b;

    static {
        ev evVar = new ev();
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.STRAIGHT, com.google.android.libraries.navigation.internal.tt.b.STRAIGHT);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.STRAIGHT_TALL, com.google.android.libraries.navigation.internal.tt.b.STRAIGHT_TALL);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.SLIGHT, com.google.android.libraries.navigation.internal.tt.b.SLIGHT);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.SLIGHT_TALL, com.google.android.libraries.navigation.internal.tt.b.SLIGHT_TALL);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.NORMAL, com.google.android.libraries.navigation.internal.tt.b.NORMAL);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.NORMAL_SHORT, com.google.android.libraries.navigation.internal.tt.b.NORMAL_SHORT);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.SHARP, com.google.android.libraries.navigation.internal.tt.b.SHARP);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.SHARP_SHORT, com.google.android.libraries.navigation.internal.tt.b.SHARP_SHORT);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.UTURN, com.google.android.libraries.navigation.internal.tt.b.UTURN);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.UTURN_SHORT, com.google.android.libraries.navigation.internal.tt.b.UTURN_SHORT);
        evVar.e(com.google.android.libraries.navigation.internal.rd.d.STUB, com.google.android.libraries.navigation.internal.tt.b.STUB);
        f5478a = jy.b(evVar.d());
        int i7 = er.f39868d;
        f5479b = new ao(0, lr.f40142a);
    }

    public static List a(List list, int i7, int i8) {
        if (i8 > 0) {
            list = list.subList(0, list.size() - i8);
            list.add(f5479b);
        }
        if (i7 <= 0) {
            return list;
        }
        List listSubList = list.subList(i7, list.size());
        listSubList.add(0, f5479b);
        return listSubList;
    }

    public static e[][] b(ao aoVar) {
        boolean z6;
        int i7;
        int i8;
        int i9 = 0;
        if (aoVar == f5479b) {
            e[][] eVarArr = (e[][]) Array.newInstance((Class<?>) e.class, 1, 1);
            eVarArr[0][0] = new e(com.google.android.libraries.navigation.internal.tt.b.DOTS, false, false);
            return eVarArr;
        }
        int i10 = aoVar.f20922b;
        boolean z7 = i10 == dp.f13678a || i10 == dp.f13679b;
        Iterator it = aoVar.f20921a.iterator();
        while (true) {
            if (!it.hasNext()) {
                z6 = true;
                break;
            }
            if (((aq) it.next()).f20923a != dt.U_TURN) {
                z6 = false;
                break;
            }
        }
        boolean z8 = true;
        int i11 = 0;
        int i12 = 0;
        for (aq aqVar : aoVar.f20921a) {
            dt dtVar = aqVar.f20923a;
            if (dtVar == dt.MERGE) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.rj.a.f34072a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1342)).p("Merge turns should never happen!");
            } else {
                if (dtVar == dt.U_TURN && !z6) {
                    if (z8 && z7) {
                        z6 = true;
                        z8 = true;
                    }
                }
                int iIntValue = ((Integer) com.google.android.libraries.navigation.internal.rj.a.f34074c.get(dtVar)).intValue();
                if (!aqVar.f20924b) {
                    iIntValue = 6 - iIntValue;
                }
                i11 |= 1 << iIntValue;
                if (true == z8) {
                    i12 = iIntValue;
                }
                z8 = false;
            }
        }
        int[] iArr = com.google.android.libraries.navigation.internal.rj.a.f34073b[i11];
        int length = iArr.length;
        com.google.android.libraries.navigation.internal.rd.f[][] fVarArr = new com.google.android.libraries.navigation.internal.rd.f[length][];
        if (i11 == 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.rj.a.f34072a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1341)).s("Guidance resulted in empty turnMask: %s", aoVar);
            fVarArr[0] = com.google.android.libraries.navigation.internal.rj.a.b();
        } else {
            int i13 = 0;
            int i14 = 0;
            while (i13 < length) {
                int i15 = iArr[i13];
                if (!z7 || ((7 << (i12 * 3)) & i15) != 0) {
                    int i16 = i9;
                    int i17 = i16;
                    while (true) {
                        i7 = i14 + 1;
                        if (i17 >= 7) {
                            break;
                        }
                        if ((i15 & (7 << (i17 * 3))) != 0) {
                            i16++;
                        }
                        i17++;
                    }
                    if (i16 == 0) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.rj.a.f34072a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1340)).y("Invalid turn at index %d, attempt=0%o, turnMask=0x%x", Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i11));
                        fVarArr[i14] = com.google.android.libraries.navigation.internal.rj.a.b();
                    } else {
                        com.google.android.libraries.navigation.internal.rd.f[] fVarArr2 = new com.google.android.libraries.navigation.internal.rd.f[i16];
                        fVarArr[i14] = fVarArr2;
                        if (((7 << (i12 * 3)) & i15) != 0) {
                            fVarArr2[0] = com.google.android.libraries.navigation.internal.rj.a.a(i12, i15, aoVar.f20922b == dp.f13678a, z6);
                            i8 = 1;
                        } else {
                            i8 = 0;
                        }
                        for (int i18 = 0; i18 < 7; i18++) {
                            if (i18 != i12 && (i15 & (7 << (i18 * 3))) != 0) {
                                fVarArr[i14][i8] = com.google.android.libraries.navigation.internal.rj.a.a(i18, i15, false, false);
                                i8++;
                            }
                        }
                        if (i16 != i8) {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.rj.a.f34072a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1339)).t("Turn size counter out-of-sync: %d vs %d", i16, i8);
                        }
                    }
                    i14 = i7;
                }
                i13++;
                i9 = 0;
            }
            if (i14 != length) {
                fVarArr = (com.google.android.libraries.navigation.internal.rd.f[][]) Arrays.copyOf(fVarArr, i14);
            }
        }
        e[][] eVarArr2 = (e[][]) Array.newInstance((Class<?>) e.class, fVarArr.length, fVarArr[0].length);
        for (int i19 = 0; i19 < fVarArr.length; i19++) {
            for (int i20 = 0; i20 < fVarArr[0].length; i20++) {
                e[] eVarArr3 = eVarArr2[i19];
                com.google.android.libraries.navigation.internal.rd.f fVar = fVarArr[i19][i20];
                com.google.android.libraries.navigation.internal.tt.b bVar = (com.google.android.libraries.navigation.internal.tt.b) f5478a.get(fVar.a());
                ar.q(bVar);
                eVarArr3[i20] = new e(bVar, fVar.c() == com.google.android.libraries.navigation.internal.rd.e.f34012b, fVar.b().booleanValue());
            }
        }
        return eVarArr2;
    }
}
