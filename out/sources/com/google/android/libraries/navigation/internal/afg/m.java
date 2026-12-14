package com.google.android.libraries.navigation.internal.afg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f20185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f20186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f20188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f20189e = 2;

    static {
        m mVar = new m();
        f20185a = mVar;
        bi.E(m.class, mVar);
    }

    private m() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f20189e);
        }
        if (i8 == 2) {
            return new dk(f20185a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new m();
        }
        if (i8 == 4) {
            return new j();
        }
        if (i8 == 5) {
            return f20185a;
        }
        if (i8 != 6) {
            this.f20189e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f20186b;
        if (bcVar == null) {
            synchronized (m.class) {
                try {
                    bcVar = f20186b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f20185a);
                        f20186b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
