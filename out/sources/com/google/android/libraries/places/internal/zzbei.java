package com.google.android.libraries.places.internal;

import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbei implements zzbel, zzbmm {
    private zzbgj zzr;
    private final Object zzs = new Object();
    private final zzbqo zzt;
    private final zzbqz zzu;
    private final zzbmq zzv;

    @GuardedBy("onReadyLock")
    private int zzw;

    @GuardedBy("onReadyLock")
    private boolean zzx;

    @GuardedBy("onReadyLock")
    private boolean zzy;

    @GuardedBy("onReadyLock")
    private final int zzz;

    protected zzbei(int i7, zzbqo zzbqoVar, zzbqz zzbqzVar) {
        this.zzt = zzbqoVar;
        this.zzu = zzbqzVar;
        zzbmq zzbmqVar = new zzbmq(this, zzaza.zza, i7, zzbqoVar, zzbqzVar);
        this.zzv = zzbmqVar;
        this.zzr = zzbmqVar;
        this.zzz = 32768;
    }

    private final void zzb() {
        boolean zZzc;
        synchronized (this.zzs) {
            zZzc = zzc();
        }
        if (zZzc) {
            zza().zzg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzc() {
        boolean z6;
        synchronized (this.zzs) {
            try {
                z6 = false;
                if (this.zzx && this.zzw < this.zzz && !this.zzy) {
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    static /* bridge */ /* synthetic */ void zzn(zzbei zzbeiVar, int i7) {
        synchronized (zzbeiVar.zzs) {
            zzbeiVar.zzw += i7;
        }
    }

    static /* bridge */ /* synthetic */ void zzo(zzbei zzbeiVar, int i7) {
        zzbgj zzbgjVar = zzbeiVar.zzr;
        zzbeiVar.zzz(new zzbeh(zzbeiVar, zzbvr.zza(), 2));
    }

    protected abstract zzbqr zza();

    protected final zzbqz zzm() {
        return this.zzu;
    }

    protected final void zzp(boolean z6) {
        if (z6) {
            this.zzr.close();
        } else {
            this.zzr.zza();
        }
    }

    protected final void zzq(zzbnv zzbnvVar) {
        try {
            this.zzr.zzb(zzbnvVar);
        } catch (Throwable th) {
            zzF(th);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmm
    public final void zzr(zzbqq zzbqqVar) {
        zza().zzf(zzbqqVar);
    }

    public final void zzs(int i7) {
        boolean z6;
        synchronized (this.zzs) {
            zzmt.zzp(this.zzx, "onStreamAllocated was not called, but it seems the stream is active");
            int i8 = this.zzw;
            int i9 = this.zzz;
            int i10 = i8 - i7;
            this.zzw = i10;
            z6 = false;
            if (i8 >= i9 && i10 < i9) {
                z6 = true;
            }
        }
        if (z6) {
            zzb();
        }
    }

    protected final void zzt() {
        zzmt.zzo(zza() != null);
        synchronized (this.zzs) {
            zzmt.zzp(!this.zzx, "Already allocated");
            this.zzx = true;
        }
        zzb();
    }

    protected final void zzu() {
        synchronized (this.zzs) {
            this.zzy = true;
        }
    }

    final void zzv() {
        this.zzv.zzf(this);
        this.zzr = this.zzv;
    }

    protected final void zzw(zzazo zzazoVar) {
        this.zzr.zzd(zzazoVar);
    }

    final void zzx(int i7) {
        this.zzr.zze(i7);
    }
}
