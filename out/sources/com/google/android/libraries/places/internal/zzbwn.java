package com.google.android.libraries.places.internal;

import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension({"SMAP\nSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Segment.kt\nokio/Segment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class zzbwn {

    @NotNull
    public static final zzbwm zza = new zzbwm(null);

    @JvmField
    @NotNull
    public final byte[] zzb;

    @JvmField
    public int zzc;

    @JvmField
    public int zzd;

    @JvmField
    public boolean zze;

    @JvmField
    public final boolean zzf;

    @JvmField
    @Nullable
    public zzbwn zzg;

    @JvmField
    @Nullable
    public zzbwn zzh;

    public zzbwn() {
        this.zzb = new byte[8192];
        this.zzf = true;
        this.zze = false;
    }

    @Nullable
    public final zzbwn zza() {
        zzbwn zzbwnVar = this.zzg;
        if (zzbwnVar == this) {
            zzbwnVar = null;
        }
        zzbwn zzbwnVar2 = this.zzh;
        Intrinsics.g(zzbwnVar2);
        zzbwnVar2.zzg = this.zzg;
        zzbwn zzbwnVar3 = this.zzg;
        Intrinsics.g(zzbwnVar3);
        zzbwnVar3.zzh = this.zzh;
        this.zzg = null;
        this.zzh = null;
        return zzbwnVar;
    }

    @NotNull
    public final zzbwn zzb(@NotNull zzbwn segment) {
        Intrinsics.j(segment, "segment");
        segment.zzh = this;
        segment.zzg = this.zzg;
        zzbwn zzbwnVar = this.zzg;
        Intrinsics.g(zzbwnVar);
        zzbwnVar.zzh = segment;
        this.zzg = segment;
        return segment;
    }

    @NotNull
    public final zzbwn zzc() {
        this.zze = true;
        return new zzbwn(this.zzb, this.zzc, this.zzd, true, false);
    }

    @NotNull
    public final zzbwn zzd(int i7) {
        zzbwn zzbwnVarZza;
        if (i7 > this.zzd - this.zzc) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i7 >= 1024) {
            zzbwnVarZza = zzc();
        } else {
            byte[] bArr = this.zzb;
            zzbwnVarZza = zzbwo.zza();
            byte[] bArr2 = zzbwnVarZza.zzb;
            int i8 = this.zzc;
            ArraysKt___ArraysJvmKt.j(bArr, bArr2, 0, i8, i8 + i7, 2, null);
        }
        zzbwnVarZza.zzd = zzbwnVarZza.zzc + i7;
        this.zzc += i7;
        zzbwn zzbwnVar = this.zzh;
        Intrinsics.g(zzbwnVar);
        zzbwnVar.zzb(zzbwnVarZza);
        return zzbwnVarZza;
    }

    public final void zze(@NotNull zzbwn sink, int i7) {
        Intrinsics.j(sink, "sink");
        if (!sink.zzf) {
            throw new IllegalStateException("only owner can write");
        }
        int i8 = sink.zzd;
        int i9 = i8 + i7;
        if (i9 > 8192) {
            if (sink.zze) {
                throw new IllegalArgumentException();
            }
            int i10 = sink.zzc;
            if (i9 - i10 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.zzb;
            ArraysKt___ArraysJvmKt.j(bArr, bArr, 0, i10, i8, 2, null);
            i8 = sink.zzd - sink.zzc;
            sink.zzd = i8;
            sink.zzc = 0;
        }
        byte[] bArr2 = this.zzb;
        byte[] bArr3 = sink.zzb;
        int i11 = this.zzc;
        ArraysKt___ArraysJvmKt.g(bArr2, bArr3, i8, i11, i11 + i7);
        sink.zzd += i7;
        this.zzc += i7;
    }

    public zzbwn(@NotNull byte[] data, int i7, int i8, boolean z6, boolean z7) {
        Intrinsics.j(data, "data");
        this.zzb = data;
        this.zzc = i7;
        this.zzd = i8;
        this.zze = z6;
        this.zzf = false;
    }
}
