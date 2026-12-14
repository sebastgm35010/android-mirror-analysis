package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzjx extends zzka {
    private String zza;
    private int zzb;
    private byte zzc;
    private int zzd;

    zzjx() {
    }

    final zzka zza(String str) {
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzka
    final zzka zzb(int i7) {
        this.zzb = i7;
        this.zzc = (byte) 1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzka
    final zzkb zzc() {
        String str;
        int i7;
        if (this.zzc == 1 && (str = this.zza) != null && (i7 = this.zzd) != 0) {
            return new zzjz(str, this.zzb, i7, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" packageName");
        }
        if (this.zzc == 0) {
            sb.append(" versionCode");
        }
        if (this.zzd == 0) {
            sb.append(" requestSource");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.places.internal.zzka
    public final zzka zzd(int i7) {
        this.zzd = i7;
        return this;
    }
}
