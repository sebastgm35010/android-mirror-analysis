package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f12660a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f12661k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adw.b f12669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f12670j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f12671l = 2;

    static {
        av avVar = new av();
        f12660a = avVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(av.class, avVar);
    }

    private av() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f12664d = xVar;
        this.f12667g = xVar;
        this.f12668h = "";
        this.f12670j = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12671l);
        }
        if (i8 == 2) {
            return new dk(f12660a, "\u0001\b\u0000\u0001\u0001\u000e\b\u0000\u0000\u0001\u0001᠌\u0000\u0003ည\u0004\u0005ᐉ\n\u0007ဈ\u000b\bင\u0005\tဈ\t\u000bည\b\u000eင\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, at.f12650a, "d", com.umeng.analytics.pro.bc.aI, "j", "e", com.umeng.analytics.pro.bc.aM, "g", "f"});
        }
        if (i8 == 3) {
            return new av();
        }
        if (i8 == 4) {
            return new as();
        }
        if (i8 == 5) {
            return f12660a;
        }
        if (i8 != 6) {
            this.f12671l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12661k;
        if (bcVar == null) {
            synchronized (av.class) {
                try {
                    bcVar = f12661k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12660a);
                        f12661k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
