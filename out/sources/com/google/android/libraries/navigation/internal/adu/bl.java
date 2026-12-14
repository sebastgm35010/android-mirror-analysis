package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bl extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bl f15687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ax f15690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15691e = 2;

    static {
        bl blVar = new bl();
        f15687a = blVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bl.class, blVar);
    }

    private bl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15691e);
        }
        if (i8 == 2) {
            return new dk(f15687a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bl();
        }
        if (i8 == 4) {
            return new bk();
        }
        if (i8 == 5) {
            return f15687a;
        }
        if (i8 != 6) {
            this.f15691e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15688b;
        if (bcVar == null) {
            synchronized (bl.class) {
                try {
                    bcVar = f15688b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15687a);
                        f15688b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
