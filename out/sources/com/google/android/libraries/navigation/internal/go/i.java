package com.google.android.libraries.navigation.internal.go;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f25076a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f25077k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25084h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25086j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f25087l;

    static {
        i iVar = new i();
        f25076a = iVar;
        bi.E(i.class, iVar);
    }

    private i() {
    }

    public static /* synthetic */ void b(i iVar) {
        iVar.f25078b |= 256;
        iVar.f25087l = false;
    }

    public static /* synthetic */ void c(i iVar) {
        iVar.f25078b |= 4;
        iVar.f25081e = false;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f25076a, "\u0001\t\u0000\u0001\u0002\n\t\u0000\u0000\u0000\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဇ\u0005\u0005ဇ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဇ\u0006\t᠌\u0007\nဇ\b", new Object[]{"b", bc.aL, "d", bc.aM, "e", "f", "g", bc.aI, "j", g.f25071a, "l"});
        }
        if (i8 == 3) {
            return new i();
        }
        if (i8 == 4) {
            return new f();
        }
        if (i8 == 5) {
            return f25076a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f25077k;
        if (bcVar == null) {
            synchronized (i.class) {
                try {
                    bcVar = f25077k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f25076a);
                        f25077k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
