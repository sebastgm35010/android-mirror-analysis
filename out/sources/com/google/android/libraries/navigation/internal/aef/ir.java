package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ir extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ir f17240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private it f17243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17244e;

    static {
        ir irVar = new ir();
        f17240a = irVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ir.class, irVar);
    }

    private ir() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17240a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ir();
        }
        if (i8 == 4) {
            return new iq();
        }
        if (i8 == 5) {
            return f17240a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17241b;
        if (bcVar == null) {
            synchronized (ir.class) {
                try {
                    bcVar = f17241b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17240a);
                        f17241b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
