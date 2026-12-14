package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;
import com.google.android.libraries.navigation.internal.abb.pv;

/* JADX INFO: loaded from: classes4.dex */
public final class jf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jf f17286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private pv f17289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17291f = 2;

    static {
        jf jfVar = new jf();
        f17286a = jfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jf.class, jfVar);
    }

    private jf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17291f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17286a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new jf();
        }
        if (i8 == 4) {
            return new je();
        }
        if (i8 == 5) {
            return f17286a;
        }
        if (i8 != 6) {
            this.f17291f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17287b;
        if (bcVar == null) {
            synchronized (jf.class) {
                try {
                    bcVar = f17287b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17286a);
                        f17287b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
