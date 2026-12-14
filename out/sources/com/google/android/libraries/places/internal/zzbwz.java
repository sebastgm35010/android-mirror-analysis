package com.google.android.libraries.places.internal;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@JvmName(name = "-SegmentedByteString")
@SourceDebugExtension({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n63#1,12:252\n85#1,14:264\n85#1,14:278\n85#1,14:292\n85#1,14:306\n63#1,12:320\n1#2:251\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n*L\n147#1:252,12\n160#1:264,14\n182#1:278,14\n202#1:292,14\n219#1:306,14\n239#1:320,12\n*E\n"})
public final class zzbwz {
    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    public static final int zza(@NotNull zzbwp zzbwpVar, int i7) {
        int i8;
        Intrinsics.j(zzbwpVar, "<this>");
        int[] iArrZzq = zzbwpVar.zzq();
        int length = zzbwpVar.zzr().length;
        Intrinsics.j(iArrZzq, "<this>");
        int i9 = length - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = i7 + 1;
            i8 = (i10 + i9) >>> 1;
            int i12 = iArrZzq[i8];
            if (i12 < i11) {
                i10 = i8 + 1;
            } else {
                if (i12 <= i11) {
                    if (i8 >= 0) {
                        return i8;
                    }
                    return ~i8;
                }
                i9 = i8 - 1;
            }
        }
        i8 = (-i10) - 1;
        if (i8 >= 0) {
            return i8;
        }
        return ~i8;
    }
}
