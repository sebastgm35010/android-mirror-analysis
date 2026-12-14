package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzus extends zzatu implements zzavg {
    private static final zzus zzb;
    private static volatile zzavn zze;
    private int zzf;
    private zzuu zzh;
    private zzuw zzi;
    private zzali zzj;
    private zzvc zzk;
    private zzvi zzl;
    private zzve zzm;
    private zzuy zzn;
    private byte zzo = 2;
    private int zzg = 1;

    static {
        zzus zzusVar = new zzus();
        zzb = zzusVar;
        zzatu.zzaE(zzus.class, zzusVar);
    }

    private zzus() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.zzo);
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0001\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007", new Object[]{"zzf", "zzg", zzur.zza, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i8 == 3) {
            return new zzus();
        }
        zzup zzupVar = null;
        if (i8 == 4) {
            return new zzuq(zzupVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            this.zzo = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzus.class) {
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
