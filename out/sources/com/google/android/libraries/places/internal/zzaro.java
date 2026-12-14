package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaro extends zzatu implements zzavg {
    private static final zzaua zzb = new zzard();
    private static final zzaro zze;
    private static volatile zzavn zzf;
    private int zzg;
    private int zzk;
    private boolean zzm;
    private double zzn;
    private int zzo;
    private int zzp;
    private boolean zzs;
    private zzarj zzt;
    private zzarl zzu;
    private zzarh zzv;
    private zzaqn zzw;
    private zzarn zzx;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzl = "";
    private String zzq = "";
    private zzatz zzr = zzatu.zzau();

    static {
        zzaro zzaroVar = new zzaro();
        zze = zzaroVar;
        zzatu.zzaE(zzaro.class, zzaroVar);
    }

    private zzaro() {
    }

    public static zzare zza() {
        return (zzare) zze.zzar();
    }

    public static zzaro zzd() {
        return zze;
    }

    static /* synthetic */ void zze(zzaro zzaroVar, String str) {
        str.getClass();
        zzaroVar.zzh = str;
    }

    static /* synthetic */ void zzf(zzaro zzaroVar, String str) {
        str.getClass();
        zzaroVar.zzi = str;
    }

    static /* synthetic */ void zzl(zzaro zzaroVar, Iterable iterable) {
        zzatz zzatzVar = zzaroVar.zzr;
        if (!zzatzVar.zzc()) {
            zzaroVar.zzr = zzatu.zzav(zzatzVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzaroVar.zzr.zzh(((zzaqb) it.next()).zza());
        }
    }

    static /* synthetic */ void zzn(zzaro zzaroVar, zzarj zzarjVar) {
        zzarjVar.getClass();
        zzaroVar.zzt = zzarjVar;
        zzaroVar.zzg |= 1;
    }

    static /* synthetic */ void zzo(zzaro zzaroVar, zzarl zzarlVar) {
        zzarlVar.getClass();
        zzaroVar.zzu = zzarlVar;
        zzaroVar.zzg |= 2;
    }

    @Override // com.google.android.libraries.places.internal.zzatu
    protected final Object zzb(int i7, Object obj, Object obj2) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return zzatu.zzaB(zze, "\u0000\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0006Ȉ\u0007\u0007\t\u0000\n\u0004\u000b,\f\u0007\rဉ\u0000\u000eဉ\u0001\u000fဉ\u0002\u0010ဉ\u0003\u0011ဉ\u0004\u0012\u0004\u0013Ȉ", new Object[]{"zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzp", "zzq"});
        }
        if (i8 == 3) {
            return new zzaro();
        }
        zzard zzardVar = null;
        if (i8 == 4) {
            return new zzare(zzardVar);
        }
        if (i8 == 5) {
            return zze;
        }
        if (i8 != 6) {
            return null;
        }
        zzavn zzatpVar = zzf;
        if (zzatpVar == null) {
            synchronized (zzaro.class) {
                try {
                    zzatpVar = zzf;
                    if (zzatpVar == null) {
                        zzatpVar = new zzatp(zze);
                        zzf = zzatpVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzatpVar;
    }
}
