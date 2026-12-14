package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class db extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final db f18004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f18005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acl.n f18010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f18012i = 2;

    static {
        db dbVar = new db();
        f18004a = dbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(db.class, dbVar);
    }

    private db() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f18012i);
        }
        if (i8 == 2) {
            return new dk(f18004a, "\u0001\u0005\u0000\u0001\u0001\u001b\u0005\u0000\u0000\u0005\u0001ᴌ\u0016\u0002ᔄ\u0000\u0003ᔄ\u0001\u0004ᔄ\u0002\u001bᐉ\u000f", new Object[]{com.umeng.analytics.pro.bc.aL, com.umeng.analytics.pro.bc.aM, cz.f17966a, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new db();
        }
        if (i8 == 4) {
            return new cy();
        }
        if (i8 == 5) {
            return f18004a;
        }
        if (i8 != 6) {
            this.f18012i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f18005b;
        if (bcVar == null) {
            synchronized (db.class) {
                try {
                    bcVar = f18005b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18004a);
                        f18005b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
