package com.google.android.libraries.navigation.internal.bm;

import com.google.android.libraries.navigation.internal.aco.bt;
import com.google.android.libraries.navigation.internal.aco.bu;
import com.google.android.libraries.navigation.internal.aco.bw;
import com.google.android.libraries.navigation.internal.aco.bx;
import com.google.android.libraries.navigation.internal.aco.by;
import com.google.android.libraries.navigation.internal.aco.kb;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static an a(kb kbVar) {
        switch (kbVar.ordinal()) {
            case 4:
            case 9:
                return an.i(1);
            case 5:
            case 10:
                return an.i(3);
            case 6:
            case 11:
                return an.i(5);
            case 7:
            case 12:
                return an.i(7);
            case 8:
            case 13:
                return an.i(9);
            case 14:
                return an.i(4);
            case 15:
                return an.i(6);
            case 16:
                return an.i(8);
            case 17:
                return an.i(0);
            case 18:
                return an.i(2);
            default:
                return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
    }

    public static an b(kb kbVar) {
        switch (kbVar.ordinal()) {
            case 4:
            case 9:
                return an.i(2);
            case 5:
            case 10:
                return an.i(4);
            case 6:
            case 11:
                return an.i(6);
            case 7:
            case 12:
                return an.i(8);
            case 8:
            case 13:
                return an.i(0);
            case 14:
                return an.i(5);
            case 15:
                return an.i(7);
            case 16:
                return an.i(9);
            case 17:
                return an.i(1);
            case 18:
                return an.i(3);
            default:
                return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
    }

    public static boolean c(bw bwVar) {
        return bwVar == bw.UNSET || bwVar == bw.UNKNOWN_LICENSE_PLATE_TYPE;
    }

    public static int d(bw bwVar) {
        if (bwVar == null) {
            return 0;
        }
        switch (bwVar.ordinal()) {
            case 2:
            case 3:
                return 1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return 2;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return 3;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                return 4;
            default:
                return 0;
        }
    }

    public static void e(int i7, bt btVar, bw bwVar) {
        int i8 = 0;
        if (c(bwVar) || d(bwVar) == i7) {
            while (i8 < ((by) btVar.f15117b).f13528f.size()) {
                bw bwVarB = bw.b(((bx) ((by) btVar.f15117b).f13528f.get(i8)).f13521c);
                if (bwVarB == null) {
                    bwVarB = bw.UNKNOWN_LICENSE_PLATE_TYPE;
                }
                if (d(bwVarB) == i7) {
                    btVar.d(i8);
                    i8--;
                }
                i8++;
            }
            if (d(bwVar) == i7) {
                bu buVar = (bu) bx.f13518a.q();
                if (!buVar.f15117b.G()) {
                    buVar.x();
                }
                bx bxVar = (bx) buVar.f15117b;
                bxVar.f13521c = bwVar.f13517t;
                bxVar.f13520b |= 1;
                btVar.c((bx) buVar.v());
            }
        }
    }
}
