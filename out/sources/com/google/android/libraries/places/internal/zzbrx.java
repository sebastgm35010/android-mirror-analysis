package com.google.android.libraries.places.internal;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
final class zzbrx extends zzbjg implements zzbsp {
    final /* synthetic */ zzbry zza;
    private final int zzb;
    private final Object zzc;

    @GuardedBy("lock")
    private List zzd;

    @GuardedBy("lock")
    private final zzbwb zze;
    private boolean zzf;
    private boolean zzg;

    @GuardedBy("lock")
    private boolean zzh;

    @GuardedBy("lock")
    private int zzi;

    @GuardedBy("lock")
    private int zzj;

    @GuardedBy("lock")
    private final zzbrk zzk;

    @GuardedBy("lock")
    private final zzbsu zzl;

    @GuardedBy("lock")
    private final zzbsf zzm;

    @GuardedBy("lock")
    private boolean zzn;
    private final zzbvs zzo;

    @GuardedBy("lock")
    private zzbsq zzp;
    private int zzq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrx(zzbry zzbryVar, int i7, zzbqo zzbqoVar, Object obj, zzbrk zzbrkVar, zzbsu zzbsuVar, zzbsf zzbsfVar, int i8, String str, zzayj zzayjVar) {
        super(i7, zzbqoVar, zzbryVar.zze(), zzayjVar);
        this.zza = zzbryVar;
        this.zze = new zzbwb();
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzn = true;
        this.zzq = -1;
        this.zzc = obj;
        this.zzk = zzbrkVar;
        this.zzl = zzbsuVar;
        this.zzm = zzbsfVar;
        this.zzi = i8;
        this.zzj = i8;
        this.zzb = i8;
        this.zzo = zzbvr.zzb(str);
    }

    static /* bridge */ /* synthetic */ void zzL(zzbrx zzbrxVar, zzbwb zzbwbVar, boolean z6, boolean z7) {
        if (zzbrxVar.zzh) {
            return;
        }
        if (!zzbrxVar.zzn) {
            zzmt.zzp(zzbrxVar.zzq != -1, "streamId should be set");
            zzbrxVar.zzl.zze(z6, zzbrxVar.zzp, zzbwbVar, z7);
        } else {
            zzbrxVar.zze.zzn(zzbwbVar, (int) zzbwbVar.zzg());
            zzbrxVar.zzf |= z6;
            zzbrxVar.zzg |= z7;
        }
    }

    static /* bridge */ /* synthetic */ void zzM(zzbrx zzbrxVar, zzbcf zzbcfVar, String str) {
        zzbry zzbryVar = zzbrxVar.zza;
        String str2 = zzbryVar.zze;
        String str3 = zzbryVar.zzc;
        boolean zZzT = zzbrxVar.zzm.zzT();
        zzmt.zzc(zzbcfVar, "headers");
        zzmt.zzc(str2, "authority");
        zzbcfVar.zzd(zzbjd.zzh);
        zzbcfVar.zzd(zzbjd.zzi);
        zzbca zzbcaVar = zzbjd.zzj;
        zzbcfVar.zzd(zzbcaVar);
        ArrayList arrayList = new ArrayList(zzbar.zza(zzbcfVar) + 7);
        if (zZzT) {
            arrayList.add(zzbrm.zzb);
        } else {
            arrayList.add(zzbrm.zza);
        }
        arrayList.add(zzbrm.zzc);
        zzbwf zzbwfVar = zzbtt.zze;
        zzbwe zzbweVar = zzbwf.zza;
        arrayList.add(new zzbtt(zzbwfVar, zzbwe.zza(str2)));
        arrayList.add(new zzbtt(zzbtt.zzc, zzbwe.zza(str)));
        arrayList.add(new zzbtt(zzbcaVar.zzd(), str3));
        arrayList.add(zzbrm.zze);
        arrayList.add(zzbrm.zzf);
        byte[][] bArrZza = zzbqu.zza(zzbcfVar);
        for (int i7 = 0; i7 < bArrZza.length; i7 += 2) {
            zzbwf zzbwfVarZzb = zzbwe.zzb(bArrZza[i7]);
            if (zzbwfVarZzb.zzn().length != 0 && zzbwfVarZzb.zzn()[0] != 58) {
                arrayList.add(new zzbtt(zzbwfVarZzb, zzbwe.zzb(bArrZza[i7 + 1])));
            }
        }
        zzbrxVar.zzd = arrayList;
        zzbrxVar.zzm.zzR(zzbrxVar.zza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("lock")
    public final void zzQ(zzbdo zzbdoVar, boolean z6, zzbcf zzbcfVar) throws EOFException {
        if (this.zzh) {
            return;
        }
        this.zzh = true;
        if (!this.zzn) {
            this.zzm.zzP(this.zzq, zzbdoVar, zzbfs.PROCESSED, z6, zzbtp.CANCEL, zzbcfVar);
            return;
        }
        this.zzm.zzQ(this.zza);
        this.zzd = null;
        zzbwb zzbwbVar = this.zze;
        zzbwbVar.zzF(zzbwbVar.zzg());
        this.zzn = false;
        if (zzbcfVar == null) {
            zzbcfVar = new zzbcf();
        }
        zzj(zzbdoVar, zzbfs.PROCESSED, true, zzbcfVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbjg
    @GuardedBy("lock")
    protected final void zzA(zzbdo zzbdoVar, boolean z6, zzbcf zzbcfVar) throws EOFException {
        zzQ(zzbdoVar, false, zzbcfVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbmm
    @GuardedBy("lock")
    public final void zzE(int i7) {
        int i8 = this.zzj - i7;
        this.zzj = i8;
        int i9 = this.zzb;
        if (i8 <= i9 * 0.5f) {
            int i10 = i9 - i8;
            this.zzi += i10;
            this.zzj = i8 + i10;
            this.zzk.zzk(this.zzq, i10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmm
    @GuardedBy("lock")
    public final void zzF(Throwable th) throws EOFException {
        zzQ(zzbdo.zze(th), true, new zzbcf());
    }

    final int zzG() {
        return this.zzq;
    }

    final zzbsq zzH() {
        zzbsq zzbsqVar;
        synchronized (this.zzc) {
            zzbsqVar = this.zzp;
        }
        return zzbsqVar;
    }

    final zzbvs zzI() {
        return this.zzo;
    }

    @GuardedBy("lock")
    public final void zzN(int i7) {
        zzmt.zzq(this.zzq == -1, "the stream has been started with id %s", i7);
        this.zzq = i7;
        this.zzp = this.zzl.zzc(this, i7);
        zzbrx zzbrxVar = this.zza.zzf;
        super.zzt();
        zzbrxVar.zzm().zzb();
        if (this.zzn) {
            this.zzk.zzj(false, false, this.zzq, 0, this.zzd);
            this.zza.zzd.zzd();
            this.zzd = null;
            if (this.zze.zzg() > 0) {
                this.zzl.zze(this.zzf, this.zzp, this.zze, this.zzg);
            }
            this.zzn = false;
        }
    }

    @GuardedBy("lock")
    public final void zzO(zzbwb zzbwbVar, boolean z6, int i7) {
        int iZzg = this.zzi - (((int) zzbwbVar.zzg()) + i7);
        this.zzi = iZzg;
        this.zzj -= i7;
        if (iZzg >= 0) {
            super.zzB(new zzbsl(zzbwbVar), z6);
        } else {
            this.zzk.zzc(this.zzq, zzbtp.FLOW_CONTROL_ERROR);
            this.zzm.zzP(this.zzq, zzbdo.zzo.zzg("Received data size exceeded our receiving window size"), zzbfs.PROCESSED, false, null, null);
        }
    }

    @GuardedBy("lock")
    public final void zzP(List list, boolean z6) {
        if (z6) {
            zzD(zzbsv.zzb(list));
        } else {
            zzC(zzbsv.zza(list));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbee, com.google.android.libraries.places.internal.zzbmm
    @GuardedBy("lock")
    public final void zze(boolean z6) {
        if (zzk()) {
            this.zzm.zzP(this.zzq, null, zzbfs.PROCESSED, false, null, null);
        } else {
            this.zzm.zzP(this.zzq, null, zzbfs.PROCESSED, false, zzbtp.CANCEL, null);
        }
        super.zze(z6);
    }

    @Override // com.google.android.libraries.places.internal.zzbel
    @GuardedBy("lock")
    public final void zzz(Runnable runnable) {
        synchronized (this.zzc) {
            runnable.run();
        }
    }
}
