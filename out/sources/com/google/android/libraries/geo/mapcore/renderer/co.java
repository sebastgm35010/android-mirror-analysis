package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class co {
    public static boolean a(dv dvVar, int i7) {
        if (i7 == 1) {
            return false;
        }
        if (i7 == 2) {
            return true;
        }
        if (i7 != 3) {
            return ((i7 == 4 || i7 == 5) && dvVar == dv.INDOOR_PASS) ? false : true;
        }
        int iOrdinal = dvVar.ordinal();
        return iOrdinal == 0 || iOrdinal == 11 || iOrdinal == 14 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 6 || iOrdinal == 7 || iOrdinal == 8;
    }
}
