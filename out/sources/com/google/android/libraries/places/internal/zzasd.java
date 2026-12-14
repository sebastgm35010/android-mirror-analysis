package com.google.android.libraries.places.internal;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes3.dex */
final class zzasd extends zzash {
    private final int zzc;

    zzasd(byte[] bArr, int i7, int i8) {
        super(bArr);
        zzask.zzj(0, i8, bArr.length);
        this.zzc = i8;
    }

    @Override // com.google.android.libraries.places.internal.zzash, com.google.android.libraries.places.internal.zzask
    public final byte zza(int i7) {
        int i8 = this.zzc;
        if (((i8 - (i7 + 1)) | i7) >= 0) {
            return this.zza[i7];
        }
        if (i7 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i7);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i7 + SearchAddress.SEPARATOR + i8);
    }

    @Override // com.google.android.libraries.places.internal.zzash, com.google.android.libraries.places.internal.zzask
    final byte zzb(int i7) {
        return this.zza[i7];
    }

    @Override // com.google.android.libraries.places.internal.zzash
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzash, com.google.android.libraries.places.internal.zzask
    public final int zzd() {
        return this.zzc;
    }
}
