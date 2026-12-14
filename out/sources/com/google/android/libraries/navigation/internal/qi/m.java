package com.google.android.libraries.navigation.internal.qi;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f33744a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f33745c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33746b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f33747d;

    static {
        m mVar = new m();
        f33744a = mVar;
        bi.E(m.class, mVar);
    }

    private m() {
    }

    public static /* synthetic */ void b(m mVar) {
        mVar.f33747d |= 1;
        mVar.f33746b = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f33744a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new m();
        }
        if (i8 == 4) {
            return new l();
        }
        if (i8 == 5) {
            return f33744a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f33745c;
        if (bcVar == null) {
            synchronized (m.class) {
                try {
                    bcVar = f33745c;
                    if (bcVar == null) {
                        bcVar = new bc(f33744a);
                        f33745c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
