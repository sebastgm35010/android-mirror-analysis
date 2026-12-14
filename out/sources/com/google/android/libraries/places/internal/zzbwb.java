package com.google.android.libraries.places.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,641:1\n89#2:642\n86#2:675\n86#2:677\n74#2:737\n74#2:763\n83#2:802\n77#2:813\n89#2:1003\n74#2:1018\n86#2:1122\n89#2:1615\n244#3,32:643\n279#3,10:678\n292#3,18:688\n414#3,2:706\n112#3:708\n416#3:709\n114#3,18:710\n313#3,9:728\n322#3,15:738\n340#3,10:753\n350#3,3:764\n348#3,25:767\n376#3,10:792\n386#3:803\n384#3,9:804\n393#3,7:814\n391#3,20:821\n682#3,60:841\n745#3,56:901\n803#3:957\n806#3:958\n807#3,6:960\n817#3,7:966\n827#3,6:973\n835#3,5:979\n867#3,6:984\n877#3:990\n878#3,11:992\n889#3,5:1004\n898#3,9:1009\n908#3,61:1019\n633#3:1080\n636#3:1081\n637#3,5:1083\n644#3:1088\n647#3,7:1089\n656#3,20:1096\n420#3:1116\n423#3,5:1117\n428#3,10:1123\n439#3,7:1133\n444#3,2:1140\n973#3:1142\n974#3,87:1144\n1064#3,48:1231\n603#3:1279\n610#3,21:1280\n1115#3,7:1301\n1125#3,7:1308\n1135#3,4:1315\n1142#3,8:1319\n1153#3,10:1327\n1166#3,14:1337\n449#3,91:1351\n543#3,40:1442\n586#3:1482\n588#3,13:1484\n1183#3:1497\n1234#3:1498\n1235#3,39:1500\n1276#3,2:1539\n1278#3,4:1542\n1285#3,3:1546\n1289#3,4:1550\n112#3:1554\n1293#3,22:1555\n114#3,18:1577\n1319#3,2:1595\n1321#3,3:1598\n112#3:1601\n1324#3,13:1602\n1337#3,13:1616\n114#3,18:1629\n1354#3,2:1647\n1357#3:1650\n112#3:1651\n1358#3,50:1652\n114#3,18:1702\n1417#3,14:1720\n1434#3,32:1734\n1469#3,12:1766\n1484#3,18:1778\n1506#3:1796\n1507#3:1798\n1512#3,34:1799\n1#4:676\n1#4:959\n1#4:991\n1#4:1082\n1#4:1143\n1#4:1483\n1#4:1499\n1#4:1541\n1#4:1549\n1#4:1597\n1#4:1649\n1#4:1797\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:642\n197#1:675\n235#1:677\n261#1:737\n264#1:763\n267#1:802\n267#1:813\n335#1:1003\n338#1:1018\n374#1:1122\n483#1:1615\n181#1:643,32\n252#1:678,10\n255#1:688,18\n258#1:706,2\n258#1:708\n258#1:709\n258#1:710,18\n261#1:728,9\n261#1:738,15\n264#1:753,10\n264#1:764,3\n264#1:767,25\n267#1:792,10\n267#1:803\n267#1:804,9\n267#1:814,7\n267#1:821,20\n279#1:841,60\n282#1:901,56\n284#1:957\n287#1:958\n287#1:960,6\n289#1:966,7\n292#1:973,6\n295#1:979,5\n329#1:984,6\n335#1:990\n335#1:992,11\n335#1:1004,5\n338#1:1009,9\n338#1:1019,61\n340#1:1080\n343#1:1081\n343#1:1083,5\n345#1:1088\n348#1:1089,7\n351#1:1096,20\n371#1:1116\n374#1:1117,5\n374#1:1123,10\n376#1:1133,7\n379#1:1140,2\n384#1:1142\n384#1:1144,87\n387#1:1231,48\n410#1:1279\n416#1:1280,21\n437#1:1301,7\n441#1:1308,7\n443#1:1315,4\n445#1:1319,8\n449#1:1327,10\n453#1:1337,14\n457#1:1351,91\n460#1:1442,40\n463#1:1482\n463#1:1484,13\n465#1:1497\n465#1:1498\n465#1:1500,39\n467#1:1539,2\n467#1:1542,4\n477#1:1546,3\n477#1:1550,4\n477#1:1554\n477#1:1555,22\n477#1:1577,18\n483#1:1595,2\n483#1:1598,3\n483#1:1601\n483#1:1602,13\n483#1:1616,13\n483#1:1629,18\n488#1:1647,2\n488#1:1650\n488#1:1651\n488#1:1652,50\n488#1:1702,18\n498#1:1720,14\n568#1:1734,32\n570#1:1766,12\n578#1:1778,18\n586#1:1796\n586#1:1798\n588#1:1799,34\n287#1:959\n335#1:991\n343#1:1082\n384#1:1143\n463#1:1483\n465#1:1499\n467#1:1541\n477#1:1549\n483#1:1597\n488#1:1649\n586#1:1797\n*E\n"})
public final class zzbwb implements Cloneable, ByteChannel, zzbwd, zzbwc {

    @JvmField
    @Nullable
    public zzbwn zza;
    private long zzb;

    public final /* synthetic */ Object clone() {
        zzbwb zzbwbVar = new zzbwb();
        if (this.zzb != 0) {
            zzbwn zzbwnVar = this.zza;
            Intrinsics.g(zzbwnVar);
            zzbwn zzbwnVarZzc = zzbwnVar.zzc();
            zzbwbVar.zza = zzbwnVarZzc;
            zzbwnVarZzc.zzh = zzbwnVarZzc;
            zzbwnVarZzc.zzg = zzbwnVarZzc;
            for (zzbwn zzbwnVar2 = zzbwnVar.zzg; zzbwnVar2 != zzbwnVar; zzbwnVar2 = zzbwnVar2.zzg) {
                zzbwn zzbwnVar3 = zzbwnVarZzc.zzh;
                Intrinsics.g(zzbwnVar3);
                Intrinsics.g(zzbwnVar2);
                zzbwnVar3.zzb(zzbwnVar2.zzc());
            }
            zzbwbVar.zzb = this.zzb;
        }
        return zzbwbVar;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, com.google.android.libraries.places.internal.zzbws
    public final void close() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbwb) {
            long j7 = this.zzb;
            zzbwb zzbwbVar = (zzbwb) obj;
            if (j7 == zzbwbVar.zzb) {
                if (j7 == 0) {
                    return true;
                }
                zzbwn zzbwnVar = this.zza;
                Intrinsics.g(zzbwnVar);
                zzbwn zzbwnVar2 = zzbwbVar.zza;
                Intrinsics.g(zzbwnVar2);
                int i7 = zzbwnVar.zzc;
                int i8 = zzbwnVar2.zzc;
                long j8 = 0;
                while (j8 < this.zzb) {
                    long jMin = Math.min(zzbwnVar.zzd - i7, zzbwnVar2.zzd - i8);
                    long j9 = 0;
                    while (j9 < jMin) {
                        int i9 = i7 + 1;
                        int i10 = i8 + 1;
                        if (zzbwnVar.zzb[i7] == zzbwnVar2.zzb[i8]) {
                            j9++;
                            i7 = i9;
                            i8 = i10;
                        }
                    }
                    if (i7 == zzbwnVar.zzd) {
                        zzbwnVar = zzbwnVar.zzg;
                        Intrinsics.g(zzbwnVar);
                        i7 = zzbwnVar.zzc;
                    }
                    if (i8 == zzbwnVar2.zzd) {
                        zzbwnVar2 = zzbwnVar2.zzg;
                        Intrinsics.g(zzbwnVar2);
                        i8 = zzbwnVar2.zzc;
                    }
                    j8 += jMin;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbwc, com.google.android.libraries.places.internal.zzbwq, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        zzbwn zzbwnVar = this.zza;
        if (zzbwnVar == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i8 = zzbwnVar.zzd;
            for (int i9 = zzbwnVar.zzc; i9 < i8; i9++) {
                i7 = (i7 * 31) + zzbwnVar.zzb[i9];
            }
            zzbwnVar = zzbwnVar.zzg;
            Intrinsics.g(zzbwnVar);
        } while (zzbwnVar != this.zza);
        return i7;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@NotNull ByteBuffer sink) throws IOException {
        Intrinsics.j(sink, "sink");
        zzbwn zzbwnVar = this.zza;
        if (zzbwnVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), zzbwnVar.zzd - zzbwnVar.zzc);
        sink.put(zzbwnVar.zzb, zzbwnVar.zzc, iMin);
        int i7 = zzbwnVar.zzc + iMin;
        zzbwnVar.zzc = i7;
        this.zzb -= (long) iMin;
        if (i7 == zzbwnVar.zzd) {
            this.zza = zzbwnVar.zza();
            zzbwo.zzb(zzbwnVar);
        }
        return iMin;
    }

    @NotNull
    public final String toString() {
        return zzz().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(@NotNull ByteBuffer source) throws IOException {
        Intrinsics.j(source, "source");
        int iRemaining = source.remaining();
        int i7 = iRemaining;
        while (i7 > 0) {
            zzbwn zzbwnVarZzB = zzB(1);
            int iMin = Math.min(i7, 8192 - zzbwnVarZzB.zzd);
            source.get(zzbwnVarZzB.zzb, zzbwnVarZzB.zzd, iMin);
            i7 -= iMin;
            zzbwnVarZzB.zzd += iMin;
        }
        this.zzb += (long) iRemaining;
        return iRemaining;
    }

    @NotNull
    public final zzbwf zzA(int i7) {
        if (i7 == 0) {
            return zzbwf.zzb;
        }
        zzbvv.zzb(this.zzb, 0L, i7);
        zzbwn zzbwnVar = this.zza;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            Intrinsics.g(zzbwnVar);
            int i11 = zzbwnVar.zzd;
            int i12 = zzbwnVar.zzc;
            if (i11 == i12) {
                throw new AssertionError("s.limit == s.pos");
            }
            i9 += i11 - i12;
            i10++;
            zzbwnVar = zzbwnVar.zzg;
        }
        byte[][] bArr = new byte[i10][];
        int[] iArr = new int[i10 + i10];
        zzbwn zzbwnVar2 = this.zza;
        int i13 = 0;
        while (i8 < i7) {
            Intrinsics.g(zzbwnVar2);
            bArr[i13] = zzbwnVar2.zzb;
            i8 += zzbwnVar2.zzd - zzbwnVar2.zzc;
            iArr[i13] = Math.min(i8, i7);
            iArr[i13 + i10] = zzbwnVar2.zzc;
            zzbwnVar2.zze = true;
            i13++;
            zzbwnVar2 = zzbwnVar2.zzg;
        }
        return new zzbwp(bArr, iArr);
    }

    @NotNull
    public final zzbwn zzB(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        zzbwn zzbwnVar = this.zza;
        if (zzbwnVar == null) {
            zzbwn zzbwnVarZza = zzbwo.zza();
            this.zza = zzbwnVarZza;
            zzbwnVarZza.zzh = zzbwnVarZza;
            zzbwnVarZza.zzg = zzbwnVarZza;
            return zzbwnVarZza;
        }
        Intrinsics.g(zzbwnVar);
        zzbwn zzbwnVar2 = zzbwnVar.zzh;
        Intrinsics.g(zzbwnVar2);
        if (zzbwnVar2.zzd + i7 <= 8192 && zzbwnVar2.zzf) {
            return zzbwnVar2;
        }
        zzbwn zzbwnVarZza2 = zzbwo.zza();
        zzbwnVar2.zzb(zzbwnVarZza2);
        return zzbwnVarZza2;
    }

    public final short zzC() throws EOFException {
        int iZzc;
        if (this.zzb < 2) {
            throw new EOFException(null);
        }
        zzbwn zzbwnVar = this.zza;
        Intrinsics.g(zzbwnVar);
        int i7 = zzbwnVar.zzc;
        int i8 = zzbwnVar.zzd;
        if (i8 - i7 < 2) {
            iZzc = ((zzc() & 255) << 8) | (zzc() & 255);
        } else {
            byte[] bArr = zzbwnVar.zzb;
            int i9 = (bArr[i7] & 255) << 8;
            int i10 = bArr[i7 + 1] & 255;
            this.zzb -= 2;
            int i11 = i7 + 2;
            if (i11 == i8) {
                this.zza = zzbwnVar.zza();
                zzbwo.zzb(zzbwnVar);
            } else {
                zzbwnVar.zzc = i11;
            }
            iZzc = i9 | i10;
        }
        return (short) iZzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbwd
    public final void zzD(long j7) throws EOFException {
        throw null;
    }

    public final void zzE(long j7) {
        this.zzb = j7;
    }

    @Override // com.google.android.libraries.places.internal.zzbwd
    public final void zzF(long j7) throws EOFException {
        while (j7 > 0) {
            zzbwn zzbwnVar = this.zza;
            if (zzbwnVar == null) {
                throw new EOFException(null);
            }
            int iMin = (int) Math.min(j7, zzbwnVar.zzd - zzbwnVar.zzc);
            long j8 = iMin;
            this.zzb -= j8;
            j7 -= j8;
            int i7 = zzbwnVar.zzc + iMin;
            zzbwnVar.zzc = i7;
            if (i7 == zzbwnVar.zzd) {
                this.zza = zzbwnVar.zza();
                zzbwo.zzb(zzbwnVar);
            }
        }
    }

    public final boolean zzG() {
        return this.zzb == 0;
    }

    @NotNull
    public final byte[] zzH(long j7) throws EOFException {
        if (j7 < 0 || j7 > 2147483647L) {
            throw new IllegalArgumentException("byteCount: " + j7);
        }
        if (this.zzb < j7) {
            throw new EOFException(null);
        }
        int i7 = (int) j7;
        byte[] sink = new byte[i7];
        Intrinsics.j(sink, "sink");
        int i8 = 0;
        while (i8 < i7) {
            int iZzd = zzd(sink, i8, i7 - i8);
            if (iZzd == -1) {
                throw new EOFException(null);
            }
            i8 += iZzd;
        }
        return sink;
    }

    @Override // com.google.android.libraries.places.internal.zzbws
    public final long zza(@NotNull zzbwb sink, long j7) {
        Intrinsics.j(sink, "sink");
        if (j7 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j7);
        }
        long j8 = this.zzb;
        if (j8 == 0) {
            return -1L;
        }
        if (j7 > j8) {
            j7 = j8;
        }
        sink.zzn(this, j7);
        return j7;
    }

    @JvmName(name = "getByte")
    public final byte zzb(long j7) {
        zzbvv.zzb(this.zzb, j7, 1L);
        zzbwn zzbwnVar = this.zza;
        if (zzbwnVar == null) {
            Intrinsics.g(null);
            throw null;
        }
        long j8 = this.zzb;
        if (j8 - j7 < j7) {
            while (j8 > j7) {
                zzbwnVar = zzbwnVar.zzh;
                Intrinsics.g(zzbwnVar);
                j8 -= (long) (zzbwnVar.zzd - zzbwnVar.zzc);
            }
            Intrinsics.g(zzbwnVar);
            return zzbwnVar.zzb[(int) ((((long) zzbwnVar.zzc) + j7) - j8)];
        }
        long j9 = 0;
        while (true) {
            long j10 = ((long) (zzbwnVar.zzd - zzbwnVar.zzc)) + j9;
            if (j10 > j7) {
                Intrinsics.g(zzbwnVar);
                return zzbwnVar.zzb[(int) ((((long) zzbwnVar.zzc) + j7) - j9)];
            }
            zzbwnVar = zzbwnVar.zzg;
            Intrinsics.g(zzbwnVar);
            j9 = j10;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbwd
    public final byte zzc() throws EOFException {
        if (this.zzb == 0) {
            throw new EOFException(null);
        }
        zzbwn zzbwnVar = this.zza;
        Intrinsics.g(zzbwnVar);
        int i7 = zzbwnVar.zzc;
        int i8 = zzbwnVar.zzd;
        int i9 = i7 + 1;
        byte b7 = zzbwnVar.zzb[i7];
        this.zzb--;
        if (i9 == i8) {
            this.zza = zzbwnVar.zza();
            zzbwo.zzb(zzbwnVar);
        } else {
            zzbwnVar.zzc = i9;
        }
        return b7;
    }

    public final int zzd(@NotNull byte[] sink, int i7, int i8) {
        Intrinsics.j(sink, "sink");
        zzbvv.zzb(sink.length, i7, i8);
        zzbwn zzbwnVar = this.zza;
        if (zzbwnVar == null) {
            return -1;
        }
        int iMin = Math.min(i8, zzbwnVar.zzd - zzbwnVar.zzc);
        int i9 = zzbwnVar.zzc;
        ArraysKt___ArraysJvmKt.g(zzbwnVar.zzb, sink, i7, i9, i9 + iMin);
        int i10 = zzbwnVar.zzc + iMin;
        zzbwnVar.zzc = i10;
        this.zzb -= (long) iMin;
        if (i10 != zzbwnVar.zzd) {
            return iMin;
        }
        this.zza = zzbwnVar.zza();
        zzbwo.zzb(zzbwnVar);
        return iMin;
    }

    @Override // com.google.android.libraries.places.internal.zzbwd
    public final int zze() throws EOFException {
        if (this.zzb < 4) {
            throw new EOFException(null);
        }
        zzbwn zzbwnVar = this.zza;
        Intrinsics.g(zzbwnVar);
        int i7 = zzbwnVar.zzc;
        int i8 = zzbwnVar.zzd;
        if (i8 - i7 < 4) {
            return ((zzc() & 255) << 24) | ((zzc() & 255) << 16) | ((zzc() & 255) << 8) | (zzc() & 255);
        }
        byte[] bArr = zzbwnVar.zzb;
        int i9 = (bArr[i7] & 255) << 24;
        int i10 = (bArr[i7 + 1] & 255) << 16;
        int i11 = (bArr[i7 + 2] & 255) << 8;
        int i12 = bArr[i7 + 3] & 255;
        this.zzb -= 4;
        int i13 = i12 | i10 | i9 | i11;
        int i14 = i7 + 4;
        if (i14 == i8) {
            this.zza = zzbwnVar.zza();
            zzbwo.zzb(zzbwnVar);
        } else {
            zzbwnVar.zzc = i14;
        }
        return i13;
    }

    public final long zzf() {
        long j7 = this.zzb;
        if (j7 == 0) {
            return 0L;
        }
        zzbwn zzbwnVar = this.zza;
        Intrinsics.g(zzbwnVar);
        zzbwn zzbwnVar2 = zzbwnVar.zzh;
        Intrinsics.g(zzbwnVar2);
        int i7 = zzbwnVar2.zzd;
        if (i7 < 8192 && zzbwnVar2.zzf) {
            j7 -= (long) (i7 - zzbwnVar2.zzc);
        }
        return j7;
    }

    @JvmName(name = "size")
    public final long zzg() {
        return this.zzb;
    }

    @NotNull
    public final String zzh(long j7, @NotNull Charset charset) throws EOFException {
        Intrinsics.j(charset, "charset");
        if (j7 < 0 || j7 > 2147483647L) {
            throw new IllegalArgumentException("byteCount: " + j7);
        }
        if (this.zzb < j7) {
            throw new EOFException();
        }
        if (j7 == 0) {
            return "";
        }
        zzbwn zzbwnVar = this.zza;
        Intrinsics.g(zzbwnVar);
        int i7 = zzbwnVar.zzc;
        int i8 = zzbwnVar.zzd;
        if (((long) i7) + j7 > i8) {
            return new String(zzH(j7), charset);
        }
        int i9 = (int) j7;
        String str = new String(zzbwnVar.zzb, i7, i9, charset);
        int i10 = i7 + i9;
        zzbwnVar.zzc = i10;
        this.zzb -= j7;
        if (i10 == i8) {
            this.zza = zzbwnVar.zza();
            zzbwo.zzb(zzbwnVar);
        }
        return str;
    }

    @NotNull
    public final String zzi() {
        return zzh(this.zzb, Charsets.UTF_8);
    }

    @NotNull
    public final String zzj(long j7) throws EOFException {
        zzbwn zzbwnVar;
        long j8;
        long j9;
        long j10;
        long j11 = this.zzb;
        long j12 = j11 < Long.MAX_VALUE ? j11 : Long.MAX_VALUE;
        if (j12 == 0 || (zzbwnVar = this.zza) == null) {
            j10 = -1;
            j9 = -1;
        } else if (j11 < 0) {
            while (j11 > 0) {
                zzbwnVar = zzbwnVar.zzh;
                Intrinsics.g(zzbwnVar);
                j11 -= (long) (zzbwnVar.zzd - zzbwnVar.zzc);
            }
            long j13 = 0;
            while (true) {
                if (j11 < j12) {
                    byte[] bArr = zzbwnVar.zzb;
                    int iMin = (int) Math.min(zzbwnVar.zzd, (((long) zzbwnVar.zzc) + j12) - j11);
                    int i7 = (int) ((((long) zzbwnVar.zzc) + j13) - j11);
                    while (true) {
                        if (i7 >= iMin) {
                            j13 = j11 + ((long) (zzbwnVar.zzd - zzbwnVar.zzc));
                            zzbwnVar = zzbwnVar.zzg;
                            Intrinsics.g(zzbwnVar);
                            j11 = j13;
                        } else if (bArr[i7] == 10) {
                            j8 = i7 - zzbwnVar.zzc;
                            j9 = j8 + j11;
                            j10 = -1;
                        } else {
                            i7++;
                        }
                    }
                } else {
                    j10 = -1;
                    j9 = -1;
                }
            }
        } else {
            j11 = 0;
            while (true) {
                long j14 = ((long) (zzbwnVar.zzd - zzbwnVar.zzc)) + j11;
                if (j14 > 0) {
                    break;
                }
                zzbwnVar = zzbwnVar.zzg;
                Intrinsics.g(zzbwnVar);
                j11 = j14;
            }
            long j15 = 0;
            while (true) {
                if (j11 < j12) {
                    byte[] bArr2 = zzbwnVar.zzb;
                    int iMin2 = (int) Math.min(zzbwnVar.zzd, (((long) zzbwnVar.zzc) + j12) - j11);
                    int i8 = (int) ((((long) zzbwnVar.zzc) + j15) - j11);
                    while (true) {
                        if (i8 >= iMin2) {
                            j15 = ((long) (zzbwnVar.zzd - zzbwnVar.zzc)) + j11;
                            zzbwnVar = zzbwnVar.zzg;
                            Intrinsics.g(zzbwnVar);
                            j11 = j15;
                        } else if (bArr2[i8] == 10) {
                            j8 = i8 - zzbwnVar.zzc;
                            j9 = j8 + j11;
                            j10 = -1;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j10 = -1;
                    j9 = -1;
                }
            }
        }
        if (j9 != j10) {
            int i9 = zzbwx.zza;
            Intrinsics.j(this, "<this>");
            if (j9 > 0) {
                long j16 = j9 + j10;
                if (zzb(j16) == 13) {
                    String strZzh = zzh(j16, Charsets.UTF_8);
                    zzF(2L);
                    return strZzh;
                }
            }
            String strZzh2 = zzh(j9, Charsets.UTF_8);
            zzF(1L);
            return strZzh2;
        }
        zzbwb out = new zzbwb();
        long jMin = Math.min(32L, this.zzb);
        Intrinsics.j(out, "out");
        zzbvv.zzb(this.zzb, 0L, jMin);
        if (jMin != 0) {
            out.zzb += jMin;
            zzbwn zzbwnVar2 = this.zza;
            long j17 = 0;
            while (true) {
                Intrinsics.g(zzbwnVar2);
                long j18 = zzbwnVar2.zzd - zzbwnVar2.zzc;
                if (j17 < j18) {
                    break;
                }
                zzbwnVar2 = zzbwnVar2.zzg;
                j17 -= j18;
            }
            while (jMin > 0) {
                Intrinsics.g(zzbwnVar2);
                zzbwn zzbwnVarZzc = zzbwnVar2.zzc();
                int i10 = zzbwnVarZzc.zzc + ((int) j17);
                zzbwnVarZzc.zzc = i10;
                zzbwnVarZzc.zzd = Math.min(i10 + ((int) jMin), zzbwnVarZzc.zzd);
                zzbwn zzbwnVar3 = out.zza;
                if (zzbwnVar3 == null) {
                    zzbwnVarZzc.zzh = zzbwnVarZzc;
                    zzbwnVarZzc.zzg = zzbwnVarZzc;
                    out.zza = zzbwnVarZzc;
                } else {
                    Intrinsics.g(zzbwnVar3);
                    zzbwn zzbwnVar4 = zzbwnVar3.zzh;
                    Intrinsics.g(zzbwnVar4);
                    zzbwnVar4.zzb(zzbwnVarZzc);
                }
                jMin -= (long) (zzbwnVarZzc.zzd - zzbwnVarZzc.zzc);
                zzbwnVar2 = zzbwnVar2.zzg;
                j17 = 0;
            }
        }
        throw new EOFException("\\n not found: limit=" + Math.min(this.zzb, Long.MAX_VALUE) + " content=" + out.zzy(out.zzb).zze() + "…");
    }

    @NotNull
    public final zzbwb zzk(@NotNull zzbwf byteString) {
        Intrinsics.j(byteString, "byteString");
        byteString.zzj(this, 0, byteString.zzc());
        return this;
    }

    @NotNull
    public final zzbwb zzl(@NotNull byte[] source, int i7, int i8) {
        Intrinsics.j(source, "source");
        long j7 = i8;
        zzbvv.zzb(source.length, i7, j7);
        int i9 = i7;
        while (true) {
            int i10 = i7 + i8;
            if (i9 >= i10) {
                this.zzb += j7;
                return this;
            }
            zzbwn zzbwnVarZzB = zzB(1);
            int iMin = Math.min(i10 - i9, 8192 - zzbwnVarZzB.zzd);
            int i11 = i9 + iMin;
            ArraysKt___ArraysJvmKt.g(source, zzbwnVarZzB.zzb, zzbwnVarZzB.zzd, i9, i11);
            zzbwnVarZzB.zzd += iMin;
            i9 = i11;
        }
    }

    @NotNull
    public final zzbwb zzm(int i7) {
        zzbwn zzbwnVarZzB = zzB(1);
        byte[] bArr = zzbwnVarZzB.zzb;
        int i8 = zzbwnVarZzB.zzd;
        zzbwnVarZzB.zzd = i8 + 1;
        bArr[i8] = (byte) i7;
        this.zzb++;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzbwq
    public final void zzn(@NotNull zzbwb source, long j7) {
        zzbwn zzbwnVar;
        Intrinsics.j(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        zzbvv.zzb(source.zzb, 0L, j7);
        while (j7 > 0) {
            zzbwn zzbwnVar2 = source.zza;
            Intrinsics.g(zzbwnVar2);
            int i7 = zzbwnVar2.zzd;
            zzbwn zzbwnVar3 = source.zza;
            Intrinsics.g(zzbwnVar3);
            long j8 = i7 - zzbwnVar3.zzc;
            int i8 = 0;
            if (j7 < j8) {
                zzbwn zzbwnVar4 = this.zza;
                if (zzbwnVar4 != null) {
                    Intrinsics.g(zzbwnVar4);
                    zzbwnVar = zzbwnVar4.zzh;
                } else {
                    zzbwnVar = null;
                }
                int i9 = (int) j7;
                if (zzbwnVar != null && zzbwnVar.zzf) {
                    if ((((long) zzbwnVar.zzd) + j7) - ((long) (zzbwnVar.zze ? 0 : zzbwnVar.zzc)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        zzbwn zzbwnVar5 = source.zza;
                        Intrinsics.g(zzbwnVar5);
                        zzbwnVar5.zze(zzbwnVar, i9);
                        source.zzb -= j7;
                        this.zzb += j7;
                        return;
                    }
                }
                zzbwn zzbwnVar6 = source.zza;
                Intrinsics.g(zzbwnVar6);
                source.zza = zzbwnVar6.zzd(i9);
            }
            zzbwn zzbwnVar7 = source.zza;
            Intrinsics.g(zzbwnVar7);
            int i10 = zzbwnVar7.zzd - zzbwnVar7.zzc;
            source.zza = zzbwnVar7.zza();
            zzbwn zzbwnVar8 = this.zza;
            if (zzbwnVar8 == null) {
                this.zza = zzbwnVar7;
                zzbwnVar7.zzh = zzbwnVar7;
                zzbwnVar7.zzg = zzbwnVar7;
            } else {
                Intrinsics.g(zzbwnVar8);
                zzbwn zzbwnVar9 = zzbwnVar8.zzh;
                Intrinsics.g(zzbwnVar9);
                zzbwnVar9.zzb(zzbwnVar7);
                zzbwn zzbwnVar10 = zzbwnVar7.zzh;
                if (zzbwnVar10 == zzbwnVar7) {
                    throw new IllegalStateException("cannot compact");
                }
                Intrinsics.g(zzbwnVar10);
                if (zzbwnVar10.zzf) {
                    int i11 = zzbwnVar7.zzd - zzbwnVar7.zzc;
                    zzbwn zzbwnVar11 = zzbwnVar7.zzh;
                    Intrinsics.g(zzbwnVar11);
                    int i12 = 8192 - zzbwnVar11.zzd;
                    zzbwn zzbwnVar12 = zzbwnVar7.zzh;
                    Intrinsics.g(zzbwnVar12);
                    if (!zzbwnVar12.zze) {
                        zzbwn zzbwnVar13 = zzbwnVar7.zzh;
                        Intrinsics.g(zzbwnVar13);
                        i8 = zzbwnVar13.zzc;
                    }
                    if (i11 <= i12 + i8) {
                        zzbwn zzbwnVar14 = zzbwnVar7.zzh;
                        Intrinsics.g(zzbwnVar14);
                        zzbwnVar7.zze(zzbwnVar14, i11);
                        zzbwnVar7.zza();
                        zzbwo.zzb(zzbwnVar7);
                    }
                }
            }
            long j9 = i10;
            source.zzb -= j9;
            this.zzb += j9;
            j7 -= j9;
        }
    }

    @NotNull
    public final zzbwb zzo(long j7) {
        if (j7 == 0) {
            zzm(48);
        } else {
            long j8 = (j7 >>> 1) | j7;
            long j9 = j8 | (j8 >>> 2);
            long j10 = j9 | (j9 >>> 4);
            long j11 = j10 | (j10 >>> 8);
            long j12 = j11 - ((j11 >>> 1) & 6148914691236517205L);
            long j13 = ((j12 >>> 2) & 3689348814741910323L) + (j12 & 3689348814741910323L);
            long j14 = ((j13 >>> 4) + j13) & 1085102592571150095L;
            long j15 = j14 + (j14 >>> 8);
            long j16 = j15 + (j15 >>> 16);
            int i7 = (int) ((((j16 & 63) + ((j16 >>> 32) & 63)) + 3) >> 2);
            zzbwn zzbwnVarZzB = zzB(i7);
            byte[] bArr = zzbwnVarZzB.zzb;
            int i8 = zzbwnVarZzB.zzd;
            int i9 = i8 + i7;
            while (true) {
                i9--;
                if (i9 < i8) {
                    break;
                }
                bArr[i9] = zzbwx.zza()[(int) (15 & j7)];
                j7 >>>= 4;
            }
            zzbwnVarZzB.zzd += i7;
            this.zzb += (long) i7;
        }
        return this;
    }

    @NotNull
    public final zzbwb zzp(int i7) {
        zzbwn zzbwnVarZzB = zzB(4);
        byte[] bArr = zzbwnVarZzB.zzb;
        int i8 = zzbwnVarZzB.zzd;
        bArr[i8] = (byte) (i7 >> 24);
        bArr[i8 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i8 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 3] = (byte) (i7 & 255);
        zzbwnVarZzB.zzd = i8 + 4;
        this.zzb += 4;
        return this;
    }

    @NotNull
    public final zzbwb zzq(int i7) {
        zzbwn zzbwnVarZzB = zzB(2);
        byte[] bArr = zzbwnVarZzB.zzb;
        int i8 = zzbwnVarZzB.zzd;
        bArr[i8] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 1] = (byte) (i7 & 255);
        zzbwnVarZzB.zzd = i8 + 2;
        this.zzb += 2;
        return this;
    }

    @JvmOverloads
    @NotNull
    public final zzbwb zzr(@NotNull OutputStream out, long j7) throws IOException {
        Intrinsics.j(out, "out");
        zzbvv.zzb(this.zzb, 0L, j7);
        zzbwn zzbwnVar = this.zza;
        while (j7 > 0) {
            Intrinsics.g(zzbwnVar);
            int iMin = (int) Math.min(j7, zzbwnVar.zzd - zzbwnVar.zzc);
            out.write(zzbwnVar.zzb, zzbwnVar.zzc, iMin);
            int i7 = zzbwnVar.zzc + iMin;
            zzbwnVar.zzc = i7;
            long j8 = iMin;
            this.zzb -= j8;
            j7 -= j8;
            if (i7 == zzbwnVar.zzd) {
                zzbwn zzbwnVarZza = zzbwnVar.zza();
                this.zza = zzbwnVarZza;
                zzbwo.zzb(zzbwnVar);
                zzbwnVar = zzbwnVarZza;
            }
        }
        return this;
    }

    @NotNull
    public final zzbwb zzs(@NotNull String string) {
        Intrinsics.j(string, "string");
        zzt(string, 0, string.length());
        return this;
    }

    @NotNull
    public final zzbwb zzt(@NotNull String string, int i7, int i8) {
        Intrinsics.j(string, "string");
        if (i8 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i8 + " < 0");
        }
        if (i8 > string.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i8 + " > " + string.length());
        }
        int i9 = 0;
        while (i9 < i8) {
            int i10 = i9 + 1;
            char cCharAt = string.charAt(i9);
            if (cCharAt < 128) {
                zzbwn zzbwnVarZzB = zzB(1);
                byte[] bArr = zzbwnVarZzB.zzb;
                int i11 = zzbwnVarZzB.zzd - i9;
                int iMin = Math.min(i8, 8192 - i11);
                bArr[i9 + i11] = (byte) cCharAt;
                i9 = i10;
                while (i9 < iMin) {
                    char cCharAt2 = string.charAt(i9);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i9 + i11] = (byte) cCharAt2;
                    i9++;
                }
                int i12 = zzbwnVarZzB.zzd;
                int i13 = (i11 + i9) - i12;
                zzbwnVarZzB.zzd = i12 + i13;
                this.zzb += (long) i13;
            } else {
                if (cCharAt < 2048) {
                    zzbwn zzbwnVarZzB2 = zzB(2);
                    byte[] bArr2 = zzbwnVarZzB2.zzb;
                    int i14 = zzbwnVarZzB2.zzd;
                    bArr2[i14] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                    bArr2[i14 + 1] = (byte) ((cCharAt & '?') | 128);
                    zzbwnVarZzB2.zzd = i14 + 2;
                    this.zzb += 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    zzbwn zzbwnVarZzB3 = zzB(3);
                    byte[] bArr3 = zzbwnVarZzB3.zzb;
                    int i15 = zzbwnVarZzB3.zzd;
                    bArr3[i15] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i15 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i15 + 2] = (byte) ((cCharAt & '?') | 128);
                    zzbwnVarZzB3.zzd = i15 + 3;
                    this.zzb += 3;
                } else {
                    char cCharAt3 = i10 < i8 ? string.charAt(i10) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 >= 57344) {
                        zzm(63);
                    } else {
                        zzbwn zzbwnVarZzB4 = zzB(4);
                        byte[] bArr4 = zzbwnVarZzB4.zzb;
                        int i16 = zzbwnVarZzB4.zzd;
                        int i17 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        bArr4[i16] = (byte) ((i17 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr4[i16 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                        bArr4[i16 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                        bArr4[i16 + 3] = (byte) ((i17 & 63) | 128);
                        zzbwnVarZzB4.zzd = i16 + 4;
                        this.zzb += 4;
                        i9 += 2;
                    }
                }
                i9 = i10;
            }
        }
        return this;
    }

    @NotNull
    public final zzbwb zzu(int i7) {
        if (i7 < 128) {
            zzm(i7);
        } else if (i7 < 2048) {
            zzbwn zzbwnVarZzB = zzB(2);
            byte[] bArr = zzbwnVarZzB.zzb;
            int i8 = zzbwnVarZzB.zzd;
            bArr[i8] = (byte) ((i7 >> 6) | PsExtractor.AUDIO_STREAM);
            bArr[i8 + 1] = (byte) ((i7 & 63) | 128);
            zzbwnVarZzB.zzd = i8 + 2;
            this.zzb += 2;
        } else if (i7 >= 55296 && i7 < 57344) {
            zzm(63);
        } else if (i7 < 65536) {
            zzbwn zzbwnVarZzB2 = zzB(3);
            byte[] bArr2 = zzbwnVarZzB2.zzb;
            int i9 = zzbwnVarZzB2.zzd;
            bArr2[i9] = (byte) ((i7 >> 12) | 224);
            bArr2[i9 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[i9 + 2] = (byte) ((i7 & 63) | 128);
            zzbwnVarZzB2.zzd = i9 + 3;
            this.zzb += 3;
        } else {
            if (i7 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x".concat(String.valueOf(zzbvv.zza(i7))));
            }
            zzbwn zzbwnVarZzB3 = zzB(4);
            byte[] bArr3 = zzbwnVarZzB3.zzb;
            int i10 = zzbwnVarZzB3.zzd;
            bArr3[i10] = (byte) ((i7 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            bArr3[i10 + 1] = (byte) (((i7 >> 12) & 63) | 128);
            bArr3[i10 + 2] = (byte) (((i7 >> 6) & 63) | 128);
            bArr3[i10 + 3] = (byte) ((i7 & 63) | 128);
            zzbwnVarZzB3.zzd = i10 + 4;
            this.zzb += 4;
        }
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzbwc
    public final /* bridge */ /* synthetic */ zzbwc zzv(int i7) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbwc
    public final /* bridge */ /* synthetic */ zzbwc zzw(int i7) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbwc
    public final /* bridge */ /* synthetic */ zzbwc zzx(String str) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbwd
    @NotNull
    public final zzbwf zzy(long j7) throws EOFException {
        if (j7 < 0 || j7 > 2147483647L) {
            throw new IllegalArgumentException("byteCount: " + j7);
        }
        if (this.zzb < j7) {
            throw new EOFException(null);
        }
        if (j7 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new zzbwf(zzH(j7));
        }
        zzbwf zzbwfVarZzA = zzA((int) j7);
        zzF(j7);
        return zzbwfVarZzA;
    }

    @NotNull
    public final zzbwf zzz() {
        long j7 = this.zzb;
        if (j7 <= 2147483647L) {
            return zzA((int) j7);
        }
        throw new IllegalStateException("size > Int.MAX_VALUE: " + j7);
    }
}
