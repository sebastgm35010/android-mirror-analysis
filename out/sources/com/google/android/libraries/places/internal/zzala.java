package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzala extends zzatu implements zzavg {
    private static final zzala zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzg = 1;
    private int zzh = 1;
    private int zzi;

    static {
        zzala zzalaVar = new zzala();
        zzb = zzalaVar;
        zzatu.zzaE(zzala.class, zzalaVar);
    }

    private zzala() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzf", "zzg", zzakz.zza, "zzh", zzaky.zza, "zzi"});
        }
        if (i8 == 3) {
            return new zzala();
        }
        zzakw zzakwVar = null;
        if (i8 == 4) {
            return new zzakx(zzakwVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzala.class) {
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
