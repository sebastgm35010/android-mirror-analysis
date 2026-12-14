package com.google.android.libraries.navigation.internal.abd;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fd extends com.google.android.libraries.navigation.internal.adh.bi implements fe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fd f10342a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10343i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10344b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public fc f10345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public es f10346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public eo f10347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10350h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10353l;

    static {
        fd fdVar = new fd();
        f10342a = fdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fd.class, fdVar);
    }

    private fd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10342a, "\u0001\u0007\u0000\u0003m¡\u0007\u0000\u0001\u0000m\u001buဇ(|ဉ\u000b\u008eဉ\f\u009fဇR ဇ,¡ဉ\u000e", new Object[]{"j", "k", "l", "b", fa.class, "f", com.umeng.analytics.pro.bc.aL, "d", com.umeng.analytics.pro.bc.aM, "g", "e"});
        }
        if (i8 == 3) {
            return new fd();
        }
        if (i8 == 4) {
            return new em();
        }
        if (i8 == 5) {
            return f10342a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10343i;
        if (bcVar == null) {
            synchronized (fd.class) {
                try {
                    bcVar = f10343i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10342a);
                        f10343i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.abd.fe
    public final eo c() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.abd.fe
    public final es d() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.abd.fe
    public final fc e() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.abd.fe
    public final List f() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.abd.fe
    public final boolean g() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.abd.fe
    public final boolean h() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.abd.fe
    public final boolean i() {
        throw null;
    }
}
