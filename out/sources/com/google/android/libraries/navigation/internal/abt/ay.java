package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ay extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ay f10952a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f10953c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10954b = dj.f15216a;

    static {
        ay ayVar = new ay();
        f10952a = ayVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ay.class, ayVar);
    }

    private ay() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10952a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", aw.class});
        }
        if (i8 == 3) {
            return new ay();
        }
        if (i8 == 4) {
            return new ax();
        }
        if (i8 == 5) {
            return f10952a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10953c;
        if (bcVar == null) {
            synchronized (ay.class) {
                try {
                    bcVar = f10953c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10952a);
                        f10953c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f10954b;
        if (bzVar.c()) {
            return;
        }
        this.f10954b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
