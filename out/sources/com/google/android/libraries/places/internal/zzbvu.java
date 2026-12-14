package com.google.android.libraries.places.internal;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@JvmName(name = "-Base64")
public final class zzbvu {

    @NotNull
    private static final byte[] zza;

    @NotNull
    private static final byte[] zzb;

    static {
        zzbwe zzbweVar = zzbwf.zza;
        zza = zzbwe.zza("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").zzn();
        zzb = zzbwe.zza("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").zzn();
    }

    public static /* synthetic */ String zza(byte[] bArr, byte[] bArr2, int i7, Object obj) {
        byte[] map = zza;
        Intrinsics.j(bArr, "<this>");
        Intrinsics.j(map, "map");
        int length = bArr.length;
        int i8 = length + 2;
        int i9 = length - (length % 3);
        byte[] bArr3 = new byte[(i8 / 3) * 4];
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = i11 + 3;
            byte b7 = bArr[i10];
            int i13 = i10 + 2;
            byte b8 = bArr[i10 + 1];
            i10 += 3;
            byte b9 = bArr[i13];
            bArr3[i11] = map[(b7 & 255) >> 2];
            bArr3[i11 + 1] = map[((b7 & 3) << 4) | ((b8 & 255) >> 4)];
            bArr3[i11 + 2] = map[((b8 & 15) << 2) | ((b9 & 255) >> 6)];
            i11 += 4;
            bArr3[i12] = map[b9 & 63];
        }
        int length2 = bArr.length - i9;
        if (length2 == 1) {
            byte b10 = bArr[i10];
            bArr3[i11] = map[(b10 & 255) >> 2];
            bArr3[i11 + 1] = map[(b10 & 3) << 4];
            bArr3[i11 + 2] = 61;
            bArr3[i11 + 3] = 61;
        } else if (length2 == 2) {
            int i14 = i10 + 1;
            byte b11 = bArr[i10];
            byte b12 = bArr[i14];
            bArr3[i11] = map[(b11 & 255) >> 2];
            bArr3[i11 + 1] = map[((b11 & 3) << 4) | ((b12 & 255) >> 4)];
            bArr3[i11 + 2] = map[(b12 & 15) << 2];
            bArr3[i11 + 3] = 61;
        }
        return zzbww.zza(bArr3);
    }
}
