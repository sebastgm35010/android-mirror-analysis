package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzaxa extends zzawz {
    zzaxa() {
    }

    @Override // com.google.android.libraries.places.internal.zzawz
    final int zza(int i7, byte[] bArr, int i8, int i9) {
        int i10 = 0;
        while (i10 < i9 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i9) {
            return 0;
        }
        while (i10 < i9) {
            int i11 = i10 + 1;
            byte b7 = bArr[i10];
            if (b7 < 0) {
                if (b7 < -32) {
                    if (i11 >= i9) {
                        return b7;
                    }
                    if (b7 >= -62) {
                        i10 += 2;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (b7 >= -16) {
                    if (i11 >= i9 - 2) {
                        return zzaxc.zza(bArr, i11, i9);
                    }
                    int i12 = i10 + 2;
                    byte b8 = bArr[i11];
                    if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                        int i13 = i10 + 3;
                        if (bArr[i12] <= -65) {
                            i10 += 4;
                            if (bArr[i13] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i11 >= i9 - 1) {
                    return zzaxc.zza(bArr, i11, i9);
                }
                int i14 = i10 + 2;
                byte b9 = bArr[i11];
                if (b9 <= -65 && ((b7 != -32 || b9 >= -96) && (b7 != -19 || b9 < -96))) {
                    i10 += 3;
                    if (bArr[i14] > -65) {
                    }
                }
                return -1;
            }
            i10 = i11;
        }
        return 0;
    }
}
