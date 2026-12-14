package com.google.android.libraries.places.internal;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
class zzash extends zzasg {
    protected final byte[] zza;

    zzash(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.libraries.places.internal.zzask
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzask) || zzd() != ((zzask) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzash)) {
            return obj.equals(this);
        }
        zzash zzashVar = (zzash) obj;
        int iZzk = zzk();
        int iZzk2 = zzashVar.zzk();
        if (iZzk != 0 && iZzk2 != 0 && iZzk != iZzk2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zzashVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + iZzd + zzd());
        }
        if (iZzd > zzashVar.zzd()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iZzd + SearchAddress.SEPARATOR + zzashVar.zzd());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzashVar.zza;
        zzashVar.zzc();
        int i7 = 0;
        int i8 = 0;
        while (i7 < iZzd) {
            if (bArr[i7] != bArr2[i8]) {
                return false;
            }
            i7++;
            i8++;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzask
    public byte zza(int i7) {
        return this.zza[i7];
    }

    @Override // com.google.android.libraries.places.internal.zzask
    byte zzb(int i7) {
        return this.zza[i7];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzask
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.libraries.places.internal.zzask
    protected final int zze(int i7, int i8, int i9) {
        return zzaud.zzb(i7, this.zza, 0, i9);
    }

    @Override // com.google.android.libraries.places.internal.zzask
    public final zzask zzf(int i7, int i8) {
        int iZzj = zzask.zzj(0, i8, zzd());
        return iZzj == 0 ? zzask.zzb : new zzasd(this.zza, 0, iZzj);
    }

    @Override // com.google.android.libraries.places.internal.zzask
    protected final String zzg(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    @Override // com.google.android.libraries.places.internal.zzask
    final void zzh(zzarz zzarzVar) throws IOException {
        zzarzVar.zza(this.zza, 0, zzd());
    }

    @Override // com.google.android.libraries.places.internal.zzask
    public final boolean zzi() {
        return zzaxc.zzf(this.zza, 0, zzd());
    }
}
