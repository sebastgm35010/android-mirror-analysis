package com.google.android.libraries.places.internal;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@JvmName(name = "-SegmentedByteString")
@SourceDebugExtension({"SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,187:1\n68#1:188\n74#1:189\n*S KotlinDebug\n*F\n+ 1 Util.kt\nokio/-SegmentedByteString\n*L\n106#1:188\n107#1:189\n*E\n"})
public final class zzbvv {

    @NotNull
    private static final zzbwa zza = new zzbwa();

    @NotNull
    public static final String zza(int i7) {
        int i8 = 0;
        char[] cArr = {zzbwy.zza()[i7 >> 28], zzbwy.zza()[(i7 >> 24) & 15], zzbwy.zza()[(i7 >> 20) & 15], zzbwy.zza()[(i7 >> 16) & 15], zzbwy.zza()[(i7 >> 12) & 15], zzbwy.zza()[(i7 >> 8) & 15], zzbwy.zza()[(i7 >> 4) & 15], zzbwy.zza()[i7 & 15]};
        while (i8 < 8 && cArr[i8] == '0') {
            i8++;
        }
        return m.s(cArr, i8, 8);
    }

    public static final void zzb(long j7, long j8, long j9) {
        if ((j8 | j9) < 0 || j8 > j7 || j7 - j8 < j9) {
            throw new ArrayIndexOutOfBoundsException("size=" + j7 + " offset=" + j8 + " byteCount=" + j9);
        }
    }

    public static final boolean zzc(@NotNull byte[] a7, int i7, @NotNull byte[] b7, int i8, int i9) {
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        for (int i10 = 0; i10 < i9; i10++) {
            if (a7[i10 + i7] != b7[i10 + i8]) {
                return false;
            }
        }
        return true;
    }
}
