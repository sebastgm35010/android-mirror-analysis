package com.google.android.libraries.places.internal;

import com.google.android.exoplayer2.C;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
final class zzbfc extends zzbip {
    final /* synthetic */ zzbfd zza;
    private final zzbgf zzb;
    private final String zzc;
    private volatile zzbdo zze;

    @GuardedBy("this")
    private zzbdo zzf;
    private final AtomicInteger zzd = new AtomicInteger(C.RATE_UNSET_INT);
    private final zzbmx zzg = new zzbfb(this);

    zzbfc(zzbfd zzbfdVar, zzbgf zzbgfVar, String str) {
        this.zza = zzbfdVar;
        this.zzb = zzbgfVar;
        zzmt.zzc(str, "authority");
        this.zzc = str;
    }

    @Override // com.google.android.libraries.places.internal.zzbip, com.google.android.libraries.places.internal.zzbfu
    public final zzbfr zza(zzbcl zzbclVar, zzbcf zzbcfVar, zzayj zzayjVar, zzayx[] zzayxVarArr) {
        return this.zzd.get() >= 0 ? new zzbil(this.zze, zzbfs.PROCESSED, zzayxVarArr) : this.zzb.zza(zzbclVar, zzbcfVar, zzayjVar, zzayxVarArr);
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    protected final zzbgf zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbip, com.google.android.libraries.places.internal.zzbml
    public final void zzd(zzbdo zzbdoVar) {
        zzmt.zzc(zzbdoVar, "status");
        synchronized (this) {
            try {
                if (this.zzd.get() < 0) {
                    this.zze = zzbdoVar;
                    this.zzd.addAndGet(Integer.MAX_VALUE);
                    if (this.zzd.get() != 0) {
                        this.zzf = zzbdoVar;
                    } else {
                        super.zzd(zzbdoVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
