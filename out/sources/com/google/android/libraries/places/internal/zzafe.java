package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzafe extends zzatu implements zzavg {
    private static final zzafe zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzg;
    private boolean zzk;
    private int zzm;
    private zzauc zzh = zzatu.zzax();
    private String zzi = "";
    private String zzj = "";
    private zzauc zzl = zzatu.zzax();

    static {
        zzafe zzafeVar = new zzafe();
        zzb = zzafeVar;
        zzatu.zzaE(zzafe.class, zzafeVar);
    }

    private zzafe() {
    }

    public static zzafd zza() {
        return (zzafd) zzb.zzar();
    }

    static /* synthetic */ void zzd(zzafe zzafeVar, String str) {
        str.getClass();
        zzauc zzaucVar = zzafeVar.zzh;
        if (!zzaucVar.zzc()) {
            zzafeVar.zzh = zzatu.zzay(zzaucVar);
        }
        zzafeVar.zzh.add(str);
    }

    static /* synthetic */ void zze(zzafe zzafeVar, int i7) {
        zzafeVar.zzf |= 16;
        zzafeVar.zzm = i7;
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006\u001a\u0007င\u0004", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i8 == 3) {
            return new zzafe();
        }
        zzadu zzaduVar = null;
        if (i8 == 4) {
            return new zzafd(zzaduVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzafe.class) {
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
