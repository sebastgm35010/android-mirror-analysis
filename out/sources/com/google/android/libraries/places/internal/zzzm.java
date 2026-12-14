package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzm extends zzatu implements zzavg {
    private static final zzzm zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzh;
    private String zzg = "";
    private zzauc zzi = zzatu.zzax();

    static {
        zzzm zzzmVar = new zzzm();
        zzb = zzzmVar;
        zzatu.zzaE(zzzm.class, zzzmVar);
    }

    private zzzm() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001b", new Object[]{"zzf", "zzg", "zzh", "zzi", zzzl.class});
        }
        if (i8 == 3) {
            return new zzzm();
        }
        zzzg zzzgVar = null;
        if (i8 == 4) {
            return new zzzj(zzzgVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzzm.class) {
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
