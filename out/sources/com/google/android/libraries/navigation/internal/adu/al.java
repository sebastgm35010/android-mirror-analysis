package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class al extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final al f15584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ax f15587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15588e = 2;

    static {
        al alVar = new al();
        f15584a = alVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(al.class, alVar);
    }

    private al() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15588e);
        }
        if (i8 == 2) {
            return new dk(f15584a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0004ᐉ\u0007", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new al();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f15584a;
        }
        if (i8 != 6) {
            this.f15588e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15585b;
        if (bcVar == null) {
            synchronized (al.class) {
                try {
                    bcVar = f15585b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15584a);
                        f15585b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
