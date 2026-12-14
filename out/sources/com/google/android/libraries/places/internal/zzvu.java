package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvu extends zzatu implements zzavg {
    private static final zzvu zzb;
    private static volatile zzavn zze;

    static {
        zzvu zzvuVar = new zzvu();
        zzb = zzvuVar;
        zzatu.zzaE(zzvu.class, zzvuVar);
    }

    private zzvu() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        zzvs zzvsVar = null;
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new zzvu();
        }
        if (i8 == 4) {
            return new zzvt(zzvsVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzvu.class) {
                try {
                    zzatpVar = zze;
                    if (zzatpVar == null) {
                        zzatpVar = new zzatp(zzb);
                        zze = zzatpVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzatpVar;
    }
}
