package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaaj extends zzatu implements zzavg {
    private static final zzaaj zzb;
    private static volatile zzavn zze;
    private int zzf;
    private long zzg;
    private zzzw zzh;
    private zzzw zzi;
    private zzaas zzj;
    private zzaae zzk;
    private zzzm zzl;
    private zzaav zzm;
    private zzaax zzn;
    private zzaal zzo;
    private zzzi zzp;
    private zzzo zzq;
    private zzaah zzr;
    private zzaan zzs;
    private zzaap zzt;

    static {
        zzaaj zzaajVar = new zzaaj();
        zzb = zzaajVar;
        zzatu.zzaE(zzaaj.class, zzaajVar);
    }

    private zzaaj() {
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zzb, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i8 == 3) {
            return new zzaaj();
        }
        zzzg zzzgVar = null;
        if (i8 == 4) {
            return new zzaai(zzzgVar);
        }
        if (i8 == 5) {
            return zzb;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zze;
        if (zzatpVar == null) {
            synchronized (zzaaj.class) {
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
