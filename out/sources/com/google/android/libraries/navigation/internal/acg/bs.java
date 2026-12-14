package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bs extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bs f12750a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12751e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12752b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f12755f = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12753c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12754d = "";

    static {
        bs bsVar = new bs();
        f12750a = bsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bs.class, bsVar);
    }

    private bs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12755f);
        }
        if (i8 == 2) {
            return new dk(f12750a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bs();
        }
        if (i8 == 4) {
            return new br();
        }
        if (i8 == 5) {
            return f12750a;
        }
        if (i8 != 6) {
            this.f12755f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12751e;
        if (bcVar == null) {
            synchronized (bs.class) {
                try {
                    bcVar = f12751e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12750a);
                        f12751e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
