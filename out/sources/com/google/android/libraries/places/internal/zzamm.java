package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzamm extends zzatu implements zzavg {
    private static final zzamm zzb;
    private static volatile zzavn zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzamm zzammVar = new zzamm();
        zzb = zzammVar;
        zzatu.zzaE(zzamm.class, zzammVar);
    }

    private zzamm() {
    }

    public final zzamf zza() {
        return this.zzf == 1 ? (zzamf) this.zzg : zzamf.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zzg", "zzf", zzamf.class, zzamh.class});
        }
        if (i8 == 3) {
            return new zzamm();
        }
        zzalz zzalzVar = null;
        if (i8 == 4) {
            return new zzamb(zzalzVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzamm.class) {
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

    public final boolean zzd() {
        return this.zzf == 1;
    }
}
