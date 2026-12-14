package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaen extends zzatu implements zzavg {
    private static final zzaen zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzaen zzaenVar = new zzaen();
        zzb = zzaenVar;
        zzatu.zzaE(zzaen.class, zzaenVar);
    }

    private zzaen() {
    }

    public static zzaem zza() {
        return (zzaem) zzb.zzar();
    }

    static /* synthetic */ void zzd(zzaen zzaenVar, int i7) {
        zzaenVar.zzf |= 1;
        zzaenVar.zzg = 1;
    }

    static /* synthetic */ void zze(zzaen zzaenVar, int i7) {
        zzaenVar.zzf |= 2;
        zzaenVar.zzh = i7;
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i8 == 3) {
            return new zzaen();
        }
        zzadu zzaduVar = null;
        if (i8 == 4) {
            return new zzaem(zzaduVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzaen.class) {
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
