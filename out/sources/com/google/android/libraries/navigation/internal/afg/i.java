package com.google.android.libraries.navigation.internal.afg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.yw.y;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f20175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f20176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y f20178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f20179e = 2;

    static {
        i iVar = new i();
        f20175a = iVar;
        bi.E(i.class, iVar);
    }

    private i() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f20179e);
        }
        if (i8 == 2) {
            return new dk(f20175a, "\u0001\u0001\u0000\u0001\t\t\u0001\u0000\u0000\u0001\tᐉ\b", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new i();
        }
        if (i8 == 4) {
            return new h();
        }
        if (i8 == 5) {
            return f20175a;
        }
        if (i8 != 6) {
            this.f20179e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f20176b;
        if (bcVar == null) {
            synchronized (i.class) {
                try {
                    bcVar = f20176b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f20175a);
                        f20176b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
