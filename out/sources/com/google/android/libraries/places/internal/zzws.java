package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzws extends zzatu implements zzavg {
    private static final zzws zzb;
    private static volatile zzavn zze;
    private int zzf;
    private int zzg;

    static {
        zzws zzwsVar = new zzws();
        zzb = zzwsVar;
        zzatu.zzaE(zzws.class, zzwsVar);
    }

    private zzws() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzf", "zzg", zzwr.zza});
        }
        if (i8 == 3) {
            return new zzws();
        }
        zzwg zzwgVar = null;
        if (i8 == 4) {
            return new zzwq(zzwgVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzws.class) {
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
