package com.google.android.libraries.places.internal;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzbdn implements zzbce {
    private static final byte[] zza = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    private zzbdn() {
        throw null;
    }

    /* synthetic */ zzbdn(zzbdm zzbdmVar) {
    }

    private static boolean zzc(byte b7) {
        return b7 < 32 || b7 >= 126 || b7 == 37;
    }

    @Override // com.google.android.libraries.places.internal.zzbce
    public final /* bridge */ /* synthetic */ Object zza(byte[] bArr) {
        int i7 = 0;
        while (true) {
            int length = bArr.length;
            if (i7 >= length) {
                return new String(bArr, 0);
            }
            byte b7 = bArr[i7];
            if (b7 < 32 || b7 >= 126 || (b7 == 37 && i7 + 2 < length)) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
                int i8 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i8 >= length2) {
                        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), zzmb.zzc);
                    }
                    int i9 = i8 + 1;
                    if (bArr[i8] == 37 && i8 + 2 < length2) {
                        try {
                            byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i9, 2, zzmb.zza), 16));
                            i8 += 3;
                        } catch (NumberFormatException unused) {
                            byteBufferAllocate.put(bArr[i8]);
                            i8 = i9;
                        }
                    }
                    byteBufferAllocate.put(bArr[i8]);
                    i8 = i9;
                }
            } else {
                i7++;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbce
    public final /* bridge */ /* synthetic */ byte[] zzb(Object obj) {
        byte[] bytes = ((String) obj).getBytes(zzmb.zzc);
        int i7 = 0;
        while (true) {
            int length = bytes.length;
            if (i7 >= length) {
                return bytes;
            }
            if (zzc(bytes[i7])) {
                byte[] bArr = new byte[((length - i7) * 3) + i7];
                if (i7 != 0) {
                    System.arraycopy(bytes, 0, bArr, 0, i7);
                }
                int i8 = i7;
                while (i7 < bytes.length) {
                    int i9 = i8 + 1;
                    byte b7 = bytes[i7];
                    if (zzc(b7)) {
                        bArr[i8] = 37;
                        byte[] bArr2 = zza;
                        bArr[i9] = bArr2[(b7 >> 4) & 15];
                        bArr[i8 + 2] = bArr2[b7 & 15];
                        i8 += 3;
                    } else {
                        bArr[i8] = b7;
                        i8 = i9;
                    }
                    i7++;
                }
                return Arrays.copyOf(bArr, i8);
            }
            i7++;
        }
    }
}
