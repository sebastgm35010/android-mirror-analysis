package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class dx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dx f16733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acg.af f16736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f16737e = 2;

    static {
        dx dxVar = new dx();
        f16733a = dxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dx.class, dxVar);
    }

    private dx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16737e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16733a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dx();
        }
        if (i8 == 4) {
            return new dw();
        }
        if (i8 == 5) {
            return f16733a;
        }
        if (i8 != 6) {
            this.f16737e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16734b;
        if (bcVar == null) {
            synchronized (dx.class) {
                try {
                    bcVar = f16734b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16733a);
                        f16734b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
