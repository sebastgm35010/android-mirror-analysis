package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzamx extends zzatu implements zzavg {
    private static final zzamx zzb;
    private static volatile zzavn zze;
    private int zzf;
    private zzaxs zzg;
    private zzauc zzh = zzatu.zzax();

    static {
        zzamx zzamxVar = new zzamx();
        zzb = zzamxVar;
        zzatu.zzaE(zzamx.class, zzamxVar);
    }

    private zzamx() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzf", "zzg", "zzh", zzaqh.class});
        }
        if (i8 == 3) {
            return new zzamx();
        }
        zzamu zzamuVar = null;
        if (i8 == 4) {
            return new zzamw(zzamuVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzamx.class) {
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
