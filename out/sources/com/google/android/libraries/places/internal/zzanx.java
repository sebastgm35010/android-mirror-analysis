package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanx extends zzatu implements zzavg {
    private static final zzanx zzb;
    private static volatile zzavn zze;
    private String zzf = "";
    private int zzg;
    private int zzh;
    private boolean zzi;

    static {
        zzanx zzanxVar = new zzanx();
        zzb = zzanxVar;
        zzatu.zzaE(zzanx.class, zzanxVar);
    }

    private zzanx() {
    }

    public static zzanw zza() {
        return (zzanw) zzb.zzar();
    }

    public static zzanx zzd() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u0007", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        if (i8 == 3) {
            return new zzanx();
        }
        zzanv zzanvVar = null;
        if (i8 == 4) {
            return new zzanw(zzanvVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzanx.class) {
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
