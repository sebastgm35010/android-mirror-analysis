package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class jn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jn f17318a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f17321d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17320b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        jn jnVar = new jn();
        f17318a = jnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jn.class, jnVar);
    }

    private jn() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17321d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17318a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", jp.class});
        }
        if (i8 == 3) {
            return new jn();
        }
        if (i8 == 4) {
            return new jm();
        }
        if (i8 == 5) {
            return f17318a;
        }
        if (i8 != 6) {
            this.f17321d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17319c;
        if (bcVar == null) {
            synchronized (jn.class) {
                try {
                    bcVar = f17319c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17318a);
                        f17319c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
