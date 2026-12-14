package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fg extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fg f12033a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f12036d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12035b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        fg fgVar = new fg();
        f12033a = fgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fg.class, fgVar);
    }

    private fg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12036d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12033a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", fe.class});
        }
        if (i8 == 3) {
            return new fg();
        }
        if (i8 == 4) {
            return new ff();
        }
        if (i8 == 5) {
            return f12033a;
        }
        if (i8 != 6) {
            this.f12036d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12034c;
        if (bcVar == null) {
            synchronized (fg.class) {
                try {
                    bcVar = f12034c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12033a);
                        f12034c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f12035b;
        if (bzVar.c()) {
            return;
        }
        this.f12035b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
