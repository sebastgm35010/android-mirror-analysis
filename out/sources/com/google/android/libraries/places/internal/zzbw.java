package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbw extends zzatu implements zzavg {
    private static final zzbw zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzg = 1;
    private zzby zzh;
    private zzbr zzi;
    private zzco zzj;
    private zzbt zzk;
    private zzca zzl;

    static {
        zzbw zzbwVar = new zzbw();
        zzb = zzbwVar;
        zzatu.zzaE(zzbw.class, zzbwVar);
    }

    private zzbw() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005", new Object[]{"zzf", "zzg", zzbv.zza, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i8 == 3) {
            return new zzbw();
        }
        zzbp zzbpVar = null;
        if (i8 == 4) {
            return new zzbu(zzbpVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzbw.class) {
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
