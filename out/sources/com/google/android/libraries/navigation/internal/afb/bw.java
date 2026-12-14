package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bw {
    @Deprecated
    public static Long a(bx bxVar, Object obj) {
        if (obj == null) {
            return null;
        }
        long jLongValue = ((Long) obj).longValue();
        long jT = bxVar.t(jLongValue);
        if (jT != bxVar.a() || bxVar.e(jLongValue)) {
            return Long.valueOf(jT);
        }
        return null;
    }

    @Deprecated
    public static Long b(bx bxVar, Long l6, Long l7) {
        long jLongValue = l6.longValue();
        boolean zE = bxVar.e(jLongValue);
        long jB = bxVar.b(jLongValue, l7.longValue());
        if (zE) {
            return Long.valueOf(jB);
        }
        return null;
    }

    @Deprecated
    public static Long c(bx bxVar, Object obj) {
        if (obj == null) {
            return null;
        }
        long jLongValue = ((Long) obj).longValue();
        if (bxVar.e(jLongValue)) {
            return Long.valueOf(bxVar.c(jLongValue));
        }
        return null;
    }

    @Deprecated
    public static boolean d(bx bxVar, Object obj) {
        if (obj == null) {
            return false;
        }
        return bxVar.e(((Long) obj).longValue());
    }
}
