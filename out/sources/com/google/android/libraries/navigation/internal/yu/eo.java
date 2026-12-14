package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class eo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eo f41335a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41336d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41337b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.b f41339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f41340f = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41338c = "";

    static {
        eo eoVar = new eo();
        f41335a = eoVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eo.class, eoVar);
    }

    private eo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41340f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41335a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဈ\u0001", new Object[]{"b", "e", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new eo();
        }
        if (i8 == 4) {
            return new en();
        }
        if (i8 == 5) {
            return f41335a;
        }
        if (i8 != 6) {
            this.f41340f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41336d;
        if (bcVar == null) {
            synchronized (eo.class) {
                try {
                    bcVar = f41336d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41335a);
                        f41336d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
