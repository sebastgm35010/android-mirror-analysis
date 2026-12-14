package com.google.android.libraries.navigation.internal.abk;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.ed;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f10665a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f10666c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ed f10667b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f10669e = 2;

    static {
        c cVar = new c();
        f10665a = cVar;
        bi.E(c.class, cVar);
    }

    private c() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10669e);
        }
        if (i8 == 2) {
            return new dk(f10665a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f10665a;
        }
        if (i8 != 6) {
            this.f10669e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f10666c;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f10666c;
                    if (bcVar == null) {
                        bcVar = new bc(f10665a);
                        f10666c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
