package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aq implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f3654a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.api.model.aq");

    @Override // com.google.android.libraries.geo.mapcore.api.model.e
    public ap a() {
        int i7 = j(0).f3783a;
        int iMin = j(0).f3784b;
        int iMax = i7;
        int iMax2 = iMin;
        int iMin2 = iMax;
        for (int i8 = 1; i8 < 4; i8++) {
            iMin2 = Math.min(iMin2, j(i8).f3783a);
            iMax = Math.max(iMax, j(i8).f3783a);
            iMin = Math.min(iMin, j(i8).f3784b);
            iMax2 = Math.max(iMax2, j(i8).f3784b);
        }
        return new ap(new z(iMin2, iMin), new z(iMax, iMax2));
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.e
    public boolean b(aq aqVar) {
        if (aqVar == null || aqVar.j(0) == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f3654a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 786)).p("Tried to intersect null region, or region with null vertex.");
            return false;
        }
        if (!r(aqVar)) {
            return false;
        }
        if (k(aqVar.j(0)) || aqVar.k(j(0))) {
            return true;
        }
        return s(aqVar);
    }

    public abstract int c();

    public z g() {
        throw null;
    }

    public abstract z j(int i7);

    public abstract boolean k(z zVar);

    public boolean l(aq aqVar) {
        if (r(aqVar)) {
            for (int i7 = 0; i7 < 4; i7++) {
                if (!k(aqVar.j(i7))) {
                    return false;
                }
            }
            if (!s(aqVar)) {
                return true;
            }
        }
        return false;
    }

    final boolean r(aq aqVar) {
        int iMin = j(0).f3783a;
        int iMin2 = j(0).f3784b;
        int iMax = iMin2;
        int iMax2 = iMin;
        for (int i7 = 1; i7 < 4; i7++) {
            iMin = Math.min(iMin, j(i7).f3783a);
            iMax2 = Math.max(iMax2, j(i7).f3783a);
            iMin2 = Math.min(iMin2, j(i7).f3784b);
            iMax = Math.max(iMax, j(i7).f3784b);
        }
        int iMax3 = aqVar.j(0).f3783a;
        int i8 = 1;
        int iMin3 = aqVar.j(0).f3784b;
        int iMax4 = iMin3;
        int iMin4 = iMax3;
        while (true) {
            aqVar.c();
            if (i8 >= 4) {
                break;
            }
            iMin4 = Math.min(iMin4, aqVar.j(i8).f3783a);
            iMax3 = Math.max(iMax3, aqVar.j(i8).f3783a);
            iMin3 = Math.min(iMin3, aqVar.j(i8).f3784b);
            iMax4 = Math.max(iMax4, aqVar.j(i8).f3784b);
            i8++;
        }
        return iMin <= iMax3 && iMin2 <= iMax4 && iMax2 >= iMin4 && iMax >= iMin3;
    }

    protected final boolean s(aq aqVar) {
        aqVar.c();
        z zVarG = g();
        z zVarG2 = aqVar.g();
        int i7 = 0;
        while (i7 < 4) {
            z zVarJ = j(i7);
            z zVar = zVarG2;
            int i8 = 0;
            while (i8 < 4) {
                z zVarJ2 = aqVar.j(i8);
                if (aa.g(zVarG, zVarJ, zVar, zVarJ2)) {
                    return true;
                }
                i8++;
                zVar = zVarJ2;
            }
            i7++;
            zVarG = zVarJ;
        }
        return false;
    }
}
