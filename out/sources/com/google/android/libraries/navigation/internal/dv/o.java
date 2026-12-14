package com.google.android.libraries.navigation.internal.dv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f23203a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile dg f23204m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23205b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adc.d f23209f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f23216n = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23206c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23207d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23208e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f23210g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f23211h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f23212i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f23213j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f23214k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f23215l = "";

    static {
        o oVar = new o();
        f23203a = oVar;
        bi.E(o.class, oVar);
    }

    private o() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f23216n);
        }
        if (i8 == 2) {
            return new dk(f23203a, "\u0004\t\u0000\u0001\u0001\f\t\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0004ဈ\u0003\u0005ᐉ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\nဈ\t\u000bဈ\n\fဈ\u000b", new Object[]{"b", bc.aL, "d", "e", "f", "g", bc.aM, "j", "k", "l"});
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f23203a;
        }
        if (i8 != 6) {
            this.f23216n = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f23204m;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f23204m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f23203a);
                        f23204m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
