package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.aco.hp;
import com.google.android.libraries.navigation.internal.aco.hr;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f10529a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f10530l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10534e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abh.b f10538i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10540k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bz f10535f = dj.f15216a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10539j = 1;

    static {
        ak akVar = new ak();
        f10529a = akVar;
        bi.E(ak.class, akVar);
    }

    private ak() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10529a, "\u0004\t\u0000\u0001\u0001\f\t\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0004င\u0002\u0007\u001b\b᠌\u0003\tင\u0004\nဉ\u0005\u000b᠌\u0006\f᠌\u0007", new Object[]{"b", bc.aL, "d", "e", "f", ai.class, "g", com.google.android.libraries.navigation.internal.zp.k.f42574a, bc.aM, bc.aI, "j", hp.f14065a, "k", hr.f14071a});
        }
        if (i8 == 3) {
            return new ak();
        }
        if (i8 == 4) {
            return new aj();
        }
        if (i8 == 5) {
            return f10529a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10530l;
        if (bcVar == null) {
            synchronized (ak.class) {
                try {
                    bcVar = f10530l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10529a);
                        f10530l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
