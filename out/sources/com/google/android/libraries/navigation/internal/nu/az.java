package com.google.android.libraries.navigation.internal.nu;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final az f29473a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f29474e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f29476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29477d;

    static {
        az azVar = new az();
        f29473a = azVar;
        bi.E(az.class, azVar);
    }

    private az() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f29473a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002᠌\u0001", new Object[]{"b", bc.aL, "d", ax.f29468a});
        }
        if (i8 == 3) {
            return new az();
        }
        if (i8 == 4) {
            return new aw();
        }
        if (i8 == 5) {
            return f29473a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f29474e;
        if (bcVar == null) {
            synchronized (az.class) {
                try {
                    bcVar = f29474e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f29473a);
                        f29474e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
