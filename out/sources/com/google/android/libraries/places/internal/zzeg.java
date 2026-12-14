package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzeg extends zzei {
    private final long zza;
    private final long zzb;

    zzeg(long j7, long j8) {
        this.zza = j7;
        this.zzb = j8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzei) {
            zzei zzeiVar = (zzei) obj;
            if (this.zza == zzeiVar.zza() && this.zzb == zzeiVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.zzb;
        long j8 = this.zza;
        return ((int) (j7 ^ (j7 >>> 32))) ^ ((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "PrimesInstant{elapsedRealtimeMs=" + this.zza + ", uptimeMillis=" + this.zzb + "}";
    }

    @Override // com.google.android.libraries.places.internal.zzei
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzei
    public final long zzb() {
        return this.zzb;
    }
}
