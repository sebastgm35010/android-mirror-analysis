package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ai extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ai f10521a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f10522h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10528g;

    static {
        ai aiVar = new ai();
        f10521a = aiVar;
        bi.E(ai.class, aiVar);
    }

    private ai() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10521a, "\u0004\u0005\u0000\u0001\u0002\u0007\u0005\u0000\u0000\u0000\u0002င\u0000\u0003င\u0001\u0004င\u0002\u0005᠌\u0003\u0007ဇ\u0004", new Object[]{"b", bc.aL, "d", "e", "f", ag.f10515a, "g"});
        }
        if (i8 == 3) {
            return new ai();
        }
        if (i8 == 4) {
            return new af();
        }
        if (i8 == 5) {
            return f10521a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10522h;
        if (bcVar == null) {
            synchronized (ai.class) {
                try {
                    bcVar = f10522h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10521a);
                        f10522h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
