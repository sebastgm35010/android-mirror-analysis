package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaei extends zzatu implements zzavg {
    private static final zzaei zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzg;

    static {
        zzaei zzaeiVar = new zzaei();
        zzb = zzaeiVar;
        zzatu.zzaE(zzaei.class, zzaeiVar);
    }

    private zzaei() {
    }

    public static zzaeh zza() {
        return (zzaeh) zzb.zzar();
    }

    static /* synthetic */ void zzd(zzaei zzaeiVar, int i7) {
        zzaeiVar.zzf |= 1;
        zzaeiVar.zzg = i7;
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i8 == 3) {
            return new zzaei();
        }
        zzadu zzaduVar = null;
        if (i8 == 4) {
            return new zzaeh(zzaduVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzaei.class) {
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
