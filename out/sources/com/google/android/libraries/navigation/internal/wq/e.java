package com.google.android.libraries.navigation.internal.wq;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f38891a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f38892f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38893b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f38895d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38894c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38896e = "";

    static {
        e eVar = new e();
        f38891a = eVar;
        bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38891a, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"d", bc.aL, "b", "e"});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f38891a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38892f;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f38892f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38891a);
                        f38892f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
