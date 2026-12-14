package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final an f13186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private al f13189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ba f13190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f13191f = 2;

    static {
        an anVar = new an();
        f13186a = anVar;
        bi.E(an.class, anVar);
    }

    private an() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13191f);
        }
        if (i8 == 2) {
            return new dk(f13186a, "\u0001\u0002\u0000\u0001\u0002'\u0002\u0000\u0000\u0001\u0002ᐉ\u0001'ဉ\u001d", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new an();
        }
        if (i8 == 4) {
            return new am();
        }
        if (i8 == 5) {
            return f13186a;
        }
        if (i8 != 6) {
            this.f13191f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13187b;
        if (bcVar == null) {
            synchronized (an.class) {
                try {
                    bcVar = f13187b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13186a);
                        f13187b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
