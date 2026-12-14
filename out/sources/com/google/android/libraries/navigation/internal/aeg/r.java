package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f18071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f18072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f18076f = 2;

    static {
        r rVar = new r();
        f18071a = rVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(r.class, rVar);
    }

    private r() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f18076f);
        }
        if (i8 == 2) {
            return new dk(f18071a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔏ\u0000\u0002ᔏ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f18071a;
        }
        if (i8 != 6) {
            this.f18076f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f18072b;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f18072b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18071a);
                        f18072b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
