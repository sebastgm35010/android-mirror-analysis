package com.google.android.libraries.navigation.internal.oi;

import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.ace.hf;
import com.google.android.libraries.navigation.internal.ace.hg;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.ql.f;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static void a(List list, ey eyVar, f fVar) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            hc hcVar = (hc) list.get(i7);
            int i8 = 0;
            while (true) {
                hg hgVar = hcVar.f12207e;
                if (hgVar == null) {
                    hgVar = hg.f12222a;
                }
                if (i8 >= hgVar.f12226d.size()) {
                    break;
                }
                hg hgVar2 = hcVar.f12207e;
                if (hgVar2 == null) {
                    hgVar2 = hg.f12222a;
                }
                int iD = hgVar2.f12226d.d(i8);
                if (eyVar.f(iD)) {
                    d(hcVar, iD, fVar);
                }
                i8++;
            }
            int i9 = 0;
            while (true) {
                hg hgVar3 = hcVar.f12207e;
                if (hgVar3 == null) {
                    hgVar3 = hg.f12222a;
                }
                if (i9 < hgVar3.f12224b.size()) {
                    hg hgVar4 = hcVar.f12207e;
                    if (hgVar4 == null) {
                        hgVar4 = hg.f12222a;
                    }
                    int iD2 = hgVar4.f12224b.d(i9);
                    if (eyVar.f(iD2)) {
                        d(hcVar, iD2, fVar);
                    }
                    i9++;
                }
            }
        }
    }

    public static boolean b(hc hcVar, ey eyVar) {
        hg hgVar = hcVar.f12207e;
        if (hgVar == null) {
            hgVar = hg.f12222a;
        }
        return e(hgVar, 2, eyVar);
    }

    public static boolean c(hc hcVar, ey eyVar) {
        hg hgVar = hcVar.f12207e;
        hg hgVar2 = hgVar == null ? hg.f12222a : hgVar;
        if (hgVar == null) {
            hgVar = hg.f12222a;
        }
        if (e(hgVar, 3, eyVar)) {
            return false;
        }
        if (hgVar2.f12224b.size() != 0) {
            hg hgVar3 = hcVar.f12207e;
            if (hgVar3 == null) {
                hgVar3 = hg.f12222a;
            }
            if (!e(hgVar3, 1, eyVar)) {
                hg hgVar4 = hcVar.f12207e;
                if (hgVar4 == null) {
                    hgVar4 = hg.f12222a;
                }
                return e(hgVar4, 2, eyVar);
            }
        }
        return true;
    }

    private static void d(hc hcVar, int i7, f fVar) {
        hg hgVar = hcVar.f12207e;
        if (hgVar == null) {
            hgVar = hg.f12222a;
        }
        for (hf hfVar : hgVar.f12227e) {
            if (hfVar.f12219b == i7) {
                fVar.a(hfVar.f12220c);
            }
        }
    }

    private static boolean e(hg hgVar, int i7, ey eyVar) {
        int i8 = i7 - 1;
        int size = i8 != 0 ? i8 != 1 ? hgVar.f12225c.size() : hgVar.f12226d.size() : hgVar.f12224b.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (eyVar.f(i8 != 0 ? i8 != 1 ? hgVar.f12225c.d(i9) : hgVar.f12226d.d(i9) : hgVar.f12224b.d(i9))) {
                return true;
            }
        }
        return false;
    }
}
