package com.google.android.libraries.places.internal;

import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckReturnValue;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbqu {
    private static final Logger zza = Logger.getLogger(zzbqu.class.getName());
    private static final byte[] zzb = Metadata.BINARY_HEADER_SUFFIX.getBytes(zzmb.zza);

    private zzbqu() {
    }

    public static byte[][] zza(zzbcf zzbcfVar) {
        int length;
        int i7;
        byte[][] bArrZzd = zzbar.zzd(zzbcfVar);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            length = bArrZzd.length;
            if (i8 >= length) {
                break;
            }
            byte[] bArr = bArrZzd[i8];
            byte[] bArr2 = bArrZzd[i8 + 1];
            if (zzc(bArr, zzb)) {
                i7 = i9 + 2;
                bArrZzd[i9] = bArr;
                bArrZzd[i9 + 1] = zzbar.zzb.zzk(bArr2, 0, bArr2.length).getBytes(zzmb.zza);
            } else {
                int length2 = bArr2.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        i7 = i9 + 2;
                        bArrZzd[i9] = bArr;
                        bArrZzd[i9 + 1] = bArr2;
                    } else {
                        byte b7 = bArr2[i10];
                        if (b7 < 32 || b7 > 126) {
                            String str = new String(bArr, zzmb.zza);
                            zza.logp(Level.WARNING, "io.grpc.internal.TransportFrameUtil", "toHttp2Headers", "Metadata key=" + str + ", value=" + Arrays.toString(bArr2) + " contains invalid ASCII characters");
                        } else {
                            i10++;
                        }
                    }
                    i8 += 2;
                }
            }
            i9 = i7;
            i8 += 2;
        }
        return i9 == length ? bArrZzd : (byte[][]) Arrays.copyOfRange(bArrZzd, 0, i9);
    }

    @CheckReturnValue
    public static byte[][] zzb(byte[][] bArr) {
        int i7 = 0;
        while (i7 < bArr.length) {
            byte[] bArr2 = bArr[i7];
            int i8 = i7 + 1;
            byte[] bArr3 = bArr[i8];
            if (zzc(bArr2, zzb)) {
                for (byte b7 : bArr3) {
                    if (b7 == 44) {
                        ArrayList arrayList = new ArrayList(bArr.length + 10);
                        for (int i9 = 0; i9 < i7; i9++) {
                            arrayList.add(bArr[i9]);
                        }
                        while (i7 < bArr.length) {
                            byte[] bArr4 = bArr[i7];
                            byte[] bArr5 = bArr[i7 + 1];
                            if (zzc(bArr4, zzb)) {
                                int i10 = 0;
                                int i11 = 0;
                                while (true) {
                                    int length = bArr5.length;
                                    if (i10 <= length) {
                                        if (i10 == length || bArr5[i10] == 44) {
                                            byte[] bArrZzl = zzsi.zzj().zzl(new String(bArr5, i11, i10 - i11, zzmb.zza));
                                            arrayList.add(bArr4);
                                            arrayList.add(bArrZzl);
                                            i11 = i10 + 1;
                                        }
                                        i10++;
                                    }
                                }
                            } else {
                                arrayList.add(bArr4);
                                arrayList.add(bArr5);
                            }
                            i7 += 2;
                        }
                        return (byte[][]) arrayList.toArray(new byte[0][]);
                    }
                }
                bArr[i8] = zzsi.zzj().zzl(new String(bArr3, zzmb.zza));
            }
            i7 += 2;
        }
        return bArr;
    }

    private static boolean zzc(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i7 = length; i7 < bArr.length; i7++) {
            if (bArr[i7] != bArr2[i7 - length]) {
                return false;
            }
        }
        return true;
    }
}
