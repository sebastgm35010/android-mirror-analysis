package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzwf extends zzatu implements zzavg {
    private static final zzwf zzb;
    private static volatile zzavn zze;
    private int zzf;
    private zzwd zzg;
    private zzwd zzh;
    private byte zzi = 2;

    static {
        zzwf zzwfVar = new zzwf();
        zzb = zzwfVar;
        zzatu.zzaE(zzwf.class, zzwfVar);
    }

    private zzwf() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i8 == 3) {
            return new zzwf();
        }
        zzwb zzwbVar = null;
        if (i8 == 4) {
            return new zzwe(zzwbVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            this.zzi = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzwf.class) {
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
