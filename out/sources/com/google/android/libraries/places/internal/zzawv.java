package com.google.android.libraries.places.internal;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzawv extends zzaww {
    zzawv(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.libraries.places.internal.zzaww
    public final double zza(Object obj, long j7) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j7));
    }

    @Override // com.google.android.libraries.places.internal.zzaww
    public final float zzb(Object obj, long j7) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j7));
    }

    /* JADX WARN: Failed to inline method: com.google.android.libraries.places.internal.zzawx.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.libraries.places.internal.zzawx.zzj(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.libraries.places.internal.zzawx.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.libraries.places.internal.zzawx.zzj(java.lang.Object, long, boolean):void */
    @Override // com.google.android.libraries.places.internal.zzaww
    public final void zzc(Object obj, long j7, boolean z6) {
        if (zzawx.zzb) {
            zzawx.zzi(obj, j7, z6);
        } else {
            zzawx.zzj(obj, j7, z6);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaww
    public final void zzd(Object obj, long j7, byte b7) {
        if (zzawx.zzb) {
            zzawx.zzD(obj, j7, b7);
        } else {
            zzawx.zzE(obj, j7, b7);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaww
    public final void zze(Object obj, long j7, double d7) {
        this.zza.putLong(obj, j7, Double.doubleToLongBits(d7));
    }

    @Override // com.google.android.libraries.places.internal.zzaww
    public final void zzf(Object obj, long j7, float f7) {
        this.zza.putInt(obj, j7, Float.floatToIntBits(f7));
    }

    @Override // com.google.android.libraries.places.internal.zzaww
    public final boolean zzg(Object obj, long j7) {
        return zzawx.zzb ? zzawx.zzt(obj, j7) : zzawx.zzu(obj, j7);
    }
}
