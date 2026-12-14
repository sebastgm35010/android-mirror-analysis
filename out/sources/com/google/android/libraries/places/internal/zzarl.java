package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzarl extends zzatu implements zzavg {
    private static final zzarl zzb;
    private static volatile zzavn zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzarl zzarlVar = new zzarl();
        zzb = zzarlVar;
        zzatu.zzaE(zzarl.class, zzarlVar);
    }

    private zzarl() {
    }

    public static zzark zza() {
        return (zzark) zzb.zzar();
    }

    static /* synthetic */ void zzd(zzarl zzarlVar, zzaki zzakiVar) {
        zzakiVar.getClass();
        zzarlVar.zzg = zzakiVar;
        zzarlVar.zzf = 1;
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"zzg", "zzf", zzaki.class});
        }
        if (i8 == 3) {
            return new zzarl();
        }
        zzard zzardVar = null;
        if (i8 == 4) {
            return new zzark(zzardVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzarl.class) {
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
