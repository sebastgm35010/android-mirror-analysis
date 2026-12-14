package com.google.android.libraries.navigation.internal.go;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.y;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f25095a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f25096g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25097b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f25101f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f25102h = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25098c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25099d = "";

    static {
        m mVar = new m();
        f25095a = mVar;
        bi.E(m.class, mVar);
    }

    private m() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f25102h);
        }
        if (i8 == 2) {
            return new dk(f25095a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဈ\u0001\u0002ဂ\u0002\u0003ᐉ\u0003\u0004ဈ\u0000", new Object[]{"b", "d", "e", "f", bc.aL});
        }
        if (i8 == 3) {
            return new m();
        }
        if (i8 == 4) {
            return new l();
        }
        if (i8 == 5) {
            return f25095a;
        }
        if (i8 != 6) {
            this.f25102h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f25096g;
        if (bcVar == null) {
            synchronized (m.class) {
                try {
                    bcVar = f25096g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f25095a);
                        f25096g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
