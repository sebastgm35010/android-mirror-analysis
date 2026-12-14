package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.yc.gv;
import com.google.android.libraries.navigation.internal.yc.gx;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f32672a = new Comparator() { // from class: com.google.android.libraries.navigation.internal.ps.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            com.google.android.libraries.navigation.internal.ace.u uVar = (com.google.android.libraries.navigation.internal.ace.u) obj;
            com.google.android.libraries.navigation.internal.ace.u uVar2 = (com.google.android.libraries.navigation.internal.ace.u) obj2;
            return com.google.android.libraries.navigation.internal.yc.cg.f39791b.c(uVar.f12477b, uVar2.f12477b).c(uVar.f12478c, uVar2.f12478c).a();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afa.bz f32673b;

    public f(com.google.android.libraries.navigation.internal.ace.y yVar) {
        if (yVar.f12485b.size() != yVar.f12486c.size()) {
            yVar.f12485b.size();
            yVar.f12486c.size();
        }
        int iMin = Math.min(yVar.f12485b.size(), yVar.f12486c.size());
        this.f32673b = new com.google.android.libraries.navigation.internal.afa.bz(iMin);
        for (int i7 = 0; i7 < iMin; i7++) {
            int iD = yVar.f12485b.d(i7);
            int iD2 = yVar.f12486c.d(i7);
            if (iD2 < 0 || iD2 >= yVar.f12487d.size()) {
                yVar.f12487d.size();
            } else {
                this.f32673b.a(iD, ((com.google.android.libraries.navigation.internal.ace.x) yVar.f12487d.get(iD2)).f12482b);
            }
        }
    }

    public static boolean a(List list, com.google.android.libraries.navigation.internal.ace.ae aeVar) {
        if (list.isEmpty()) {
            return false;
        }
        int iA = com.google.android.libraries.navigation.internal.ace.ag.a(aeVar.f11467c);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.ace.ag.f11472c;
        }
        if (iA == 0) {
            throw null;
        }
        int i7 = iA - 1;
        if (i7 == 1) {
            Iterator it = aeVar.f11466b.iterator();
            while (it.hasNext()) {
                if (b(list, (com.google.android.libraries.navigation.internal.ace.aa) it.next())) {
                    return true;
                }
            }
            return false;
        }
        if (i7 != 2 || aeVar.f11466b.isEmpty()) {
            return false;
        }
        Iterator it2 = aeVar.f11466b.iterator();
        while (it2.hasNext()) {
            if (!b(list, (com.google.android.libraries.navigation.internal.ace.aa) it2.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean b(List list, com.google.android.libraries.navigation.internal.ace.aa aaVar) {
        int iA = com.google.android.libraries.navigation.internal.ace.ag.a(aaVar.f11459c);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.ace.ag.f11471b;
        }
        if (iA == 0) {
            throw null;
        }
        int i7 = iA - 1;
        if (i7 == 1) {
            com.google.android.libraries.navigation.internal.adh.bz bzVar = aaVar.f11458b;
            if (!list.isEmpty() && !bzVar.isEmpty()) {
                gv gvVarI = gx.i(list.iterator());
                gv gvVarI2 = gx.i(bzVar.iterator());
                while (gvVarI.hasNext() && gvVarI2.hasNext()) {
                    int iCompare = f32672a.compare((com.google.android.libraries.navigation.internal.ace.u) gvVarI.a(), (com.google.android.libraries.navigation.internal.ace.u) gvVarI2.a());
                    if (iCompare == 0) {
                        return true;
                    }
                    if (iCompare < 0) {
                        gvVarI.next();
                    } else {
                        gvVarI2.next();
                    }
                }
            }
            return false;
        }
        if (i7 != 2) {
            return false;
        }
        com.google.android.libraries.navigation.internal.adh.bz bzVar2 = aaVar.f11458b;
        if (!list.isEmpty() && !bzVar2.isEmpty()) {
            gv gvVarI3 = gx.i(list.iterator());
            gv gvVarI4 = gx.i(bzVar2.iterator());
            while (gvVarI3.hasNext() && gvVarI4.hasNext()) {
                int iCompare2 = f32672a.compare((com.google.android.libraries.navigation.internal.ace.u) gvVarI3.a(), (com.google.android.libraries.navigation.internal.ace.u) gvVarI4.a());
                if (iCompare2 == 0) {
                    gvVarI3.next();
                    gvVarI4.next();
                } else if (iCompare2 < 0) {
                    gvVarI3.next();
                }
            }
            if (!gvVarI4.hasNext()) {
                return true;
            }
        }
        return false;
    }
}
