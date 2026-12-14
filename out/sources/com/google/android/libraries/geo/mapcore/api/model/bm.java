package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bm {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f3740e;

    public abstract int a();

    public abstract z c(int i7);

    public bl d() {
        throw null;
    }

    public abstract void e(int i7, z[] zVarArr);

    public abstract boolean g(z zVar);

    public boolean j(aq aqVar) {
        if (!d().j(aqVar)) {
            return false;
        }
        if (g(aqVar.j(0)) || aqVar.k(c(0))) {
            return true;
        }
        int iA = a();
        z zVar = ((ap) aqVar).f3650a;
        z[] zVarArr = new z[2];
        for (int i7 = 0; i7 < iA; i7++) {
            e(i7, zVarArr);
            int i8 = 0;
            z zVar2 = zVar;
            while (i8 < 4) {
                z zVarJ = aqVar.j(i8);
                if (aa.g(zVarArr[0], zVarArr[1], zVar2, zVarJ)) {
                    return true;
                }
                i8++;
                zVar2 = zVarJ;
            }
        }
        return false;
    }
}
