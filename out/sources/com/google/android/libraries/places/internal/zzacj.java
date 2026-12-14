package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacj extends zzatu implements zzavg {
    private static final zzacj zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private zzadh zzk;
    private zzacr zzl;
    private zzadf zzm;
    private int zzn;
    private int zzo;

    static {
        zzacj zzacjVar = new zzacj();
        zzb = zzacjVar;
        zzatu.zzaE(zzacj.class, zzacjVar);
    }

    private zzacj() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\b᠌\u0007\t᠌\b", new Object[]{"zzf", "zzg", zzacg.zza, "zzh", zzaci.zza, "zzi", "zzj", zzacf.zza, "zzk", "zzl", "zzm", "zzn", zzacd.zza, "zzo", zzach.zza});
        }
        if (i8 == 3) {
            return new zzacj();
        }
        zzabf zzabfVar = null;
        if (i8 == 4) {
            return new zzace(zzabfVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzacj.class) {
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
