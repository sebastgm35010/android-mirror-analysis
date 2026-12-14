package com.google.android.libraries.places.internal;

import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n+ 2 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n63#2,12:141\n63#2,12:153\n104#2,2:165\n106#2,26:168\n135#2,5:194\n142#2:199\n145#2,3:200\n63#2,8:203\n148#2,8:211\n71#2,4:219\n156#2:223\n63#2,12:224\n160#2:236\n85#2,10:237\n161#2,9:247\n95#2,4:256\n170#2,2:260\n179#2,4:262\n85#2,10:266\n183#2,3:276\n95#2,4:279\n186#2:283\n195#2,8:284\n85#2,10:292\n203#2,3:302\n95#2,4:305\n206#2:309\n215#2,5:310\n85#2,10:315\n220#2,3:325\n95#2,4:328\n223#2:332\n226#2,4:333\n234#2,6:337\n63#2,8:343\n240#2,7:351\n71#2,4:358\n247#2,2:362\n1#3:167\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n*L\n54#1:141,12\n66#1:153,12\n78#1:165,2\n78#1:168,26\n80#1:194,5\n82#1:199\n84#1:200,3\n84#1:203,8\n84#1:211,8\n84#1:219,4\n84#1:223\n90#1:224,12\n96#1:236\n96#1:237,10\n96#1:247,9\n96#1:256,4\n96#1:260,2\n103#1:262,4\n103#1:266,10\n103#1:276,3\n103#1:279,4\n103#1:283\n110#1:284,8\n110#1:292,10\n110#1:302,3\n110#1:305,4\n110#1:309\n117#1:310,5\n117#1:315,10\n117#1:325,3\n117#1:328,4\n117#1:332\n131#1:333,4\n133#1:337,6\n133#1:343,8\n133#1:351,7\n133#1:358,4\n133#1:362,2\n78#1:167\n*E\n"})
public final class zzbwp extends zzbwf {

    @NotNull
    private final transient byte[][] zzc;

    @NotNull
    private final transient int[] zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbwp(@NotNull byte[][] segments, @NotNull int[] directory) {
        super(zzbwf.zzb.zzn());
        Intrinsics.j(segments, "segments");
        Intrinsics.j(directory, "directory");
        this.zzc = segments;
        this.zzd = directory;
    }

    private final zzbwf zzs() {
        return new zzbwf(zzp());
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbwf) {
            zzbwf zzbwfVar = (zzbwf) obj;
            if (zzbwfVar.zzc() == zzc() && zzk(0, zzbwfVar, 0, zzc())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final int hashCode() {
        int iZzb = zzb();
        if (iZzb != 0) {
            return iZzb;
        }
        byte[][] bArr = this.zzc;
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        while (true) {
            int length = bArr.length;
            if (i7 >= length) {
                zzh(i8);
                return i8;
            }
            int[] iArr = this.zzd;
            byte[][] bArr2 = this.zzc;
            int i10 = iArr[length + i7];
            int i11 = iArr[i7];
            int i12 = (i11 - i9) + i10;
            byte[] bArr3 = bArr2[i7];
            while (i10 < i12) {
                i8 = (i8 * 31) + bArr3[i10];
                i10++;
            }
            i7++;
            i9 = i11;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    @NotNull
    public final String toString() {
        return zzs().toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final byte zza(int i7) {
        zzbvv.zzb(this.zzd[this.zzc.length - 1], i7, 1L);
        int iZza = zzbwz.zza(this, i7);
        int i8 = iZza == 0 ? 0 : this.zzd[iZza - 1];
        int[] iArr = this.zzd;
        byte[][] bArr = this.zzc;
        return bArr[iZza][(i7 - i8) + iArr[bArr.length + iZza]];
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final int zzc() {
        return this.zzd[this.zzc.length - 1];
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    @NotNull
    public final String zze() {
        return zzs().zze();
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    @NotNull
    public final zzbwf zzg() {
        return zzs().zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final void zzj(@NotNull zzbwb buffer, int i7, int i8) {
        int i9;
        Intrinsics.j(buffer, "buffer");
        int iZza = zzbwz.zza(this, 0);
        int i10 = 0;
        while (i10 < i8) {
            if (iZza == 0) {
                iZza = 0;
                i9 = 0;
            } else {
                i9 = this.zzd[iZza - 1];
            }
            int[] iArr = this.zzd;
            int i11 = iArr[iZza] - i9;
            int i12 = iArr[this.zzc.length + iZza];
            int iMin = Math.min(i8, i11 + i9) - i10;
            int i13 = i12 + (i10 - i9);
            zzbwn zzbwnVar = new zzbwn(this.zzc[iZza], i13, i13 + iMin, true, false);
            zzbwn zzbwnVar2 = buffer.zza;
            if (zzbwnVar2 == null) {
                zzbwnVar.zzh = zzbwnVar;
                zzbwnVar.zzg = zzbwnVar;
                buffer.zza = zzbwnVar;
            } else {
                Intrinsics.g(zzbwnVar2);
                zzbwn zzbwnVar3 = zzbwnVar2.zzh;
                Intrinsics.g(zzbwnVar3);
                zzbwnVar3.zzb(zzbwnVar);
            }
            i10 += iMin;
            iZza++;
        }
        buffer.zzE(buffer.zzg() + ((long) i8));
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final boolean zzk(int i7, @NotNull zzbwf other, int i8, int i9) {
        int i10;
        Intrinsics.j(other, "other");
        if (zzc() - i9 < 0) {
            return false;
        }
        int iZza = zzbwz.zza(this, 0);
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            if (iZza == 0) {
                iZza = 0;
                i10 = 0;
            } else {
                i10 = this.zzd[iZza - 1];
            }
            int[] iArr = this.zzd;
            int i13 = iArr[iZza] - i10;
            int i14 = iArr[this.zzc.length + iZza];
            int iMin = Math.min(i9, i13 + i10) - i11;
            if (!other.zzl(i12, this.zzc[iZza], i14 + (i11 - i10), iMin)) {
                return false;
            }
            i12 += iMin;
            i11 += iMin;
            iZza++;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    public final boolean zzl(int i7, @NotNull byte[] other, int i8, int i9) {
        int i10;
        Intrinsics.j(other, "other");
        if (i7 < 0 || i7 > zzc() - i9 || i8 < 0 || i8 > other.length - i9) {
            return false;
        }
        int i11 = i9 + i7;
        int iZza = zzbwz.zza(this, i7);
        while (i7 < i11) {
            if (iZza == 0) {
                iZza = 0;
                i10 = 0;
            } else {
                i10 = this.zzd[iZza - 1];
            }
            int[] iArr = this.zzd;
            int i12 = iArr[iZza] - i10;
            int i13 = iArr[this.zzc.length + iZza];
            int iMin = Math.min(i11, i12 + i10) - i7;
            if (!zzbvv.zzc(this.zzc[iZza], i13 + (i7 - i10), other, i8, iMin)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iZza++;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    @NotNull
    public final byte[] zzo() {
        return zzp();
    }

    @Override // com.google.android.libraries.places.internal.zzbwf
    @NotNull
    public final byte[] zzp() {
        byte[] bArr = new byte[zzc()];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            byte[][] bArr2 = this.zzc;
            int length = bArr2.length;
            if (i7 >= length) {
                return bArr;
            }
            int[] iArr = this.zzd;
            int i10 = iArr[length + i7];
            int i11 = iArr[i7];
            int i12 = i11 - i8;
            ArraysKt___ArraysJvmKt.g(bArr2[i7], bArr, i9, i10, i10 + i12);
            i9 += i12;
            i7++;
            i8 = i11;
        }
    }

    @NotNull
    public final int[] zzq() {
        return this.zzd;
    }

    @NotNull
    public final byte[][] zzr() {
        return this.zzc;
    }
}
