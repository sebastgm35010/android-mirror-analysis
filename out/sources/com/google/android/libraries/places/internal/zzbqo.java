package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public final class zzbqo {
    public static final zzbqo zza = new zzbqo(new zzbdr[0]);
    private final zzbdr[] zzb;
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    zzbqo(zzbdr[] zzbdrVarArr) {
        this.zzb = zzbdrVarArr;
    }

    public static zzbqo zza(zzayx[] zzayxVarArr, zzaye zzayeVar, zzbcf zzbcfVar) {
        zzbqo zzbqoVar = new zzbqo(zzayxVarArr);
        for (zzayx zzayxVar : zzayxVarArr) {
        }
        return zzbqoVar;
    }

    public final void zzb() {
        int i7 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i7 >= zzbdrVarArr.length) {
                return;
            }
            i7++;
        }
    }

    public final void zzc(zzbcf zzbcfVar) {
        int i7 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i7 >= zzbdrVarArr.length) {
                return;
            }
            i7++;
        }
    }

    public final void zzd() {
        int i7 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i7 >= zzbdrVarArr.length) {
                return;
            }
            i7++;
        }
    }

    public final void zze(int i7) {
        int i8 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i8 >= zzbdrVarArr.length) {
                return;
            }
            zzbdr zzbdrVar = zzbdrVarArr[i8];
            i8++;
        }
    }

    public final void zzf(int i7, long j7, long j8) {
        int i8 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i8 >= zzbdrVarArr.length) {
                return;
            }
            zzbdr zzbdrVar = zzbdrVarArr[i8];
            i8++;
        }
    }

    public final void zzg(long j7) {
        int i7 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i7 >= zzbdrVarArr.length) {
                return;
            }
            zzbdr zzbdrVar = zzbdrVarArr[i7];
            i7++;
        }
    }

    public final void zzh(long j7) {
        int i7 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i7 >= zzbdrVarArr.length) {
                return;
            }
            zzbdr zzbdrVar = zzbdrVarArr[i7];
            i7++;
        }
    }

    public final void zzi(int i7) {
        int i8 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i8 >= zzbdrVarArr.length) {
                return;
            }
            zzbdr zzbdrVar = zzbdrVarArr[i8];
            i8++;
        }
    }

    public final void zzj(int i7, long j7, long j8) {
        int i8 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i8 >= zzbdrVarArr.length) {
                return;
            }
            zzbdr zzbdrVar = zzbdrVarArr[i8];
            i8++;
        }
    }

    public final void zzk(long j7) {
        int i7 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i7 >= zzbdrVarArr.length) {
                return;
            }
            zzbdr zzbdrVar = zzbdrVarArr[i7];
            i7++;
        }
    }

    public final void zzl(long j7) {
        int i7 = 0;
        while (true) {
            zzbdr[] zzbdrVarArr = this.zzb;
            if (i7 >= zzbdrVarArr.length) {
                return;
            }
            zzbdrVarArr[i7].zza(j7);
            i7++;
        }
    }

    public final void zzm(zzbdo zzbdoVar) {
        if (this.zzc.compareAndSet(false, true)) {
            for (zzbdr zzbdrVar : this.zzb) {
            }
        }
    }
}
