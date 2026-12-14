package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class li extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final li f17518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f17521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17523f = 2;

    static {
        li liVar = new li();
        f17518a = liVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(li.class, liVar);
    }

    private li() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17523f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17518a, "\u0001\u0002\u0000\u0001\u0003\u0006\u0002\u0000\u0000\u0001\u0003ဉ\u0004\u0006ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new li();
        }
        if (i8 == 4) {
            return new lh();
        }
        if (i8 == 5) {
            return f17518a;
        }
        if (i8 != 6) {
            this.f17523f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17519b;
        if (bcVar == null) {
            synchronized (li.class) {
                try {
                    bcVar = f17519b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17518a);
                        f17519b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
