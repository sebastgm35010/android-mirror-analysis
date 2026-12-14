package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzua extends zzatu implements zzavg {
    private static final zzua zzb;
    private static volatile zzavn zze;
    private int zzf;
    private zztp zzg;
    private int zzh;
    private int zzi;

    static {
        zzua zzuaVar = new zzua();
        zzb = zzuaVar;
        zzatu.zzaE(zzua.class, zzuaVar);
    }

    private zzua() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzf", "zzg", "zzh", zztz.zza, "zzi"});
        }
        if (i8 == 3) {
            return new zzua();
        }
        zztn zztnVar = null;
        if (i8 == 4) {
            return new zzty(zztnVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzua.class) {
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
