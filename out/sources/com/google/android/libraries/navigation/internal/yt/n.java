package com.google.android.libraries.navigation.internal.yt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f40923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p f40926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p f40927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p f40928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p f40929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p f40930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f40931i = 2;

    static {
        n nVar = new n();
        f40923a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40931i);
        }
        if (i8 == 2) {
            return new dk(f40923a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0005\u0001ᐉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005ᐉ\u0004", new Object[]{bc.aL, "d", "e", "f", "g", bc.aM});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f40923a;
        }
        if (i8 != 6) {
            this.f40931i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40924b;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f40924b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40923a);
                        f40924b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
