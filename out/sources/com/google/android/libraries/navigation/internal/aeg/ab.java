package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f17685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f17686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17691g = 2;

    static {
        ab abVar = new ab();
        f17685a = abVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ab.class, abVar);
    }

    private ab() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17691g);
        }
        if (i8 == 2) {
            return new dk(f17685a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f17685a;
        }
        if (i8 != 6) {
            this.f17691g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17686b;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f17686b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17685a);
                        f17686b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
