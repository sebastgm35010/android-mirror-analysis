package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagw extends zzatu implements zzavg {
    private static final zzagw zzb;
    private static volatile zzavn zze;
    private int zzf;
    private zzafe zzg;
    private int zzh;
    private int zzi;
    private zzaho zzj;

    static {
        zzagw zzagwVar = new zzagw();
        zzb = zzagwVar;
        zzatu.zzaE(zzagw.class, zzagwVar);
    }

    private zzagw() {
    }

    public static zzagu zza() {
        return (zzagu) zzb.zzar();
    }

    static /* synthetic */ void zzd(zzagw zzagwVar, int i7) {
        zzagwVar.zzf |= 4;
        zzagwVar.zzi = i7;
    }

    static /* synthetic */ void zze(zzagw zzagwVar, zzaho zzahoVar) {
        zzahoVar.getClass();
        zzagwVar.zzj = zzahoVar;
        zzagwVar.zzf |= 8;
    }

    static /* synthetic */ void zzf(zzagw zzagwVar, int i7) {
        zzagwVar.zzh = i7 - 1;
        zzagwVar.zzf |= 2;
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003င\u0002\u0004ဉ\u0003", new Object[]{"zzf", "zzg", "zzh", zzagv.zza, "zzi", "zzj"});
        }
        if (i8 == 3) {
            return new zzagw();
        }
        zzadu zzaduVar = null;
        if (i8 == 4) {
            return new zzagu(zzaduVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzagw.class) {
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
