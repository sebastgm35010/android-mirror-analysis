package com.google.android.libraries.places.internal;

import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n43#2,7:365\n53#2:372\n56#2:373\n64#2,4:374\n68#2:379\n70#2:381\n76#2,23:382\n104#2,23:405\n131#2,2:428\n133#2,9:431\n145#2:440\n148#2:441\n151#2:442\n154#2:443\n162#2:444\n172#2,3:445\n171#2:448\n185#2,2:449\n190#2:451\n194#2:452\n198#2:453\n202#2:454\n206#2,7:455\n219#2:462\n223#2,8:463\n235#2,4:471\n244#2,5:475\n253#2,6:480\n259#2,9:487\n322#2,8:496\n131#2,2:504\n133#2,9:507\n333#2,9:516\n68#3:378\n74#3:380\n74#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n"})
public class zzbwf implements Serializable, Comparable {

    @NotNull
    public static final zzbwe zza = new zzbwe(null);

    @JvmField
    @NotNull
    public static final zzbwf zzb = new zzbwf(new byte[0]);

    @NotNull
    private final byte[] zzc;
    private transient int zzd;

    @Nullable
    private transient String zze;

    public zzbwf(@NotNull byte[] data) {
        Intrinsics.j(data, "data");
        this.zzc = data;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zzbwf other = (zzbwf) obj;
        Intrinsics.j(other, "other");
        int iZzc = zzc();
        int iZzc2 = other.zzc();
        int iMin = Math.min(iZzc, iZzc2);
        for (int i7 = 0; i7 < iMin; i7++) {
            int iZza = zza(i7) & 255;
            int iZza2 = other.zza(i7) & 255;
            if (iZza != iZza2) {
                if (iZza < iZza2) {
                    return -1;
                }
                return 1;
            }
        }
        if (iZzc == iZzc2) {
            return 0;
        }
        if (iZzc < iZzc2) {
            return -1;
        }
        return 1;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbwf) {
            zzbwf zzbwfVar = (zzbwf) obj;
            int iZzc = zzbwfVar.zzc();
            byte[] bArr = this.zzc;
            int length = bArr.length;
            if (iZzc == length && zzbwfVar.zzl(0, bArr, 0, length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i7 = this.zzd;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = Arrays.hashCode(this.zzc);
        this.zzd = iHashCode;
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c A[EDGE_INSN: B:17:0x002c->B:125:0x014b BREAK  A[LOOP:0: B:6:0x0010->B:33:0x0050]] */
    @NotNull
    public String toString() {
        int i7;
        byte[] bArr = this.zzc;
        int length = bArr.length;
        if (length == 0) {
            return "[size=0]";
        }
        int i8 = zzbwy.zza;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        loop0: while (i9 < length) {
            byte b7 = bArr[i9];
            if (b7 < 0) {
                if ((b7 >> 5) != -2) {
                    if ((b7 >> 4) != -2) {
                        if ((b7 >> 3) != -2) {
                            if (i10 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                        int i12 = i9 + 3;
                        if (length > i12) {
                            byte b8 = bArr[i9 + 1];
                            if ((b8 & 192) != 128) {
                                if (i10 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            byte b9 = bArr[i9 + 2];
                            if ((b9 & 192) != 128) {
                                if (i10 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            byte b10 = bArr[i12];
                            if ((b10 & 192) != 128) {
                                if (i10 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            int i13 = (((b10 ^ UnsignedBytes.MAX_POWER_OF_TWO) ^ (b9 << 6)) ^ (b8 << 12)) ^ (b7 << 18);
                            if (i13 <= 1114111) {
                                if (i13 >= 55296 && i13 < 57344) {
                                    if (i10 == 64) {
                                        break;
                                    }
                                    i11 = -1;
                                    break;
                                }
                                if (i13 >= 65536) {
                                    i7 = i10 + 1;
                                    if (i10 == 64) {
                                        break;
                                    }
                                    i11 += 2;
                                    Unit unit = Unit.f48771a;
                                    i9 += 4;
                                    i10 = i7;
                                } else {
                                    if (i10 == 64) {
                                        break;
                                    }
                                    i11 = -1;
                                    break;
                                }
                            } else {
                                if (i10 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                        } else {
                            if (i10 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                    } else {
                        int i14 = i9 + 2;
                        if (length > i14) {
                            byte b11 = bArr[i9 + 1];
                            if ((b11 & 192) != 128) {
                                if (i10 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            byte b12 = bArr[i14];
                            if ((b12 & 192) != 128) {
                                if (i10 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                            int i15 = ((b12 ^ UnsignedBytes.MAX_POWER_OF_TWO) ^ (b11 << 6)) ^ (b7 << 12);
                            if (i15 >= 2048) {
                                if (i15 >= 55296 && i15 < 57344) {
                                    if (i10 == 64) {
                                        break;
                                    }
                                    i11 = -1;
                                    break;
                                }
                                i7 = i10 + 1;
                                if (i10 == 64) {
                                    break;
                                }
                                if (i15 == 65533) {
                                    i11 = -1;
                                    break;
                                }
                                i9 += 3;
                                i11 += i15 < 65536 ? 1 : 2;
                                Unit unit2 = Unit.f48771a;
                                i10 = i7;
                            } else {
                                if (i10 == 64) {
                                    break;
                                }
                                i11 = -1;
                                break;
                            }
                        } else {
                            if (i10 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                    }
                } else {
                    int i16 = i9 + 1;
                    if (length > i16) {
                        byte b13 = bArr[i16];
                        if ((b13 & 192) != 128) {
                            if (i10 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                        int i17 = (b7 << 6) ^ (b13 ^ UnsignedBytes.MAX_POWER_OF_TWO);
                        if (i17 >= 128) {
                            i7 = i10 + 1;
                            if (i10 != 64) {
                                if (i17 < 160 || i17 == 65533) {
                                    i11 = -1;
                                    break;
                                }
                                i9 += 2;
                                i11 += i17 < 65536 ? 1 : 2;
                                Unit unit3 = Unit.f48771a;
                                i10 = i7;
                            } else {
                                break;
                            }
                        } else {
                            if (i10 == 64) {
                                break;
                            }
                            i11 = -1;
                            break;
                        }
                    } else {
                        if (i10 == 64) {
                            break;
                        }
                        i11 = -1;
                        break;
                    }
                }
            } else {
                i7 = i10 + 1;
                if (i10 == 64) {
                    break;
                }
                if (b7 == 10 || b7 == 13 || (b7 >= 32 && b7 < 127)) {
                    i11++;
                    i9++;
                    while (true) {
                        if (i9 >= length) {
                            continue;
                        } else {
                            byte b14 = bArr[i9];
                            if (b14 >= 0) {
                                i9++;
                                int i18 = i7 + 1;
                                if (i7 == 64) {
                                    break loop0;
                                }
                                if (b14 == 10 || b14 == 13 || (b14 >= 32 && b14 < 127)) {
                                    i11++;
                                    i7 = i18;
                                }
                            } else {
                                continue;
                            }
                        }
                        i10 = i7;
                    }
                }
                i11 = -1;
                break;
            }
        }
        if (i11 != -1) {
            String strZzf = zzf();
            String strSubstring = strZzf.substring(0, i11);
            Intrinsics.i(strSubstring, "substring(...)");
            String strE = m.E(m.E(m.E(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (i11 >= strZzf.length()) {
                return "[text=" + strE + "]";
            }
            return "[size=" + this.zzc.length + " text=" + strE + "…]";
        }
        int length2 = this.zzc.length;
        if (length2 <= 64) {
            return "[hex=" + zze() + "]";
        }
        Intrinsics.j(this, "<this>");
        byte[] bArr2 = this.zzc;
        int length3 = bArr2.length;
        if (length3 < 64) {
            throw new IllegalArgumentException("endIndex > length(" + length3 + ")");
        }
        return "[size=" + length2 + " hex=" + (length3 != 64 ? new zzbwf(ArraysKt___ArraysJvmKt.l(bArr2, 0, 64)) : this).zze() + "…]";
    }

    public byte zza(int i7) {
        return this.zzc[i7];
    }

    public final int zzb() {
        return this.zzd;
    }

    public int zzc() {
        return this.zzc.length;
    }

    @NotNull
    public final String zzd() {
        return zzbvu.zza(this.zzc, null, 1, null);
    }

    @NotNull
    public String zze() {
        byte[] bArr = this.zzc;
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i7 = 0;
        for (byte b7 : bArr) {
            cArr[i7] = zzbwy.zza()[(b7 >> 4) & 15];
            cArr[i7 + 1] = zzbwy.zza()[b7 & 15];
            i7 += 2;
        }
        return m.r(cArr);
    }

    @NotNull
    public final String zzf() {
        String str = this.zze;
        if (str != null) {
            return str;
        }
        String strZza = zzbww.zza(zzo());
        this.zze = strZza;
        return strZza;
    }

    @NotNull
    public zzbwf zzg() {
        int i7 = 0;
        while (true) {
            byte[] bArr = this.zzc;
            int length = bArr.length;
            if (i7 >= length) {
                return this;
            }
            int i8 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 >= 65 && b7 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, length);
                Intrinsics.i(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i7] = (byte) (b7 + 32);
                while (i8 < bArrCopyOf.length) {
                    int i9 = i8 + 1;
                    byte b8 = bArrCopyOf[i8];
                    if (b8 >= 65 && b8 <= 90) {
                        bArrCopyOf[i8] = (byte) (b8 + 32);
                    }
                    i8 = i9;
                }
                return new zzbwf(bArrCopyOf);
            }
            i7 = i8;
        }
    }

    public final void zzh(int i7) {
        this.zzd = i7;
    }

    public final void zzi(@Nullable String str) {
        this.zze = str;
    }

    public void zzj(@NotNull zzbwb buffer, int i7, int i8) {
        Intrinsics.j(buffer, "buffer");
        int i9 = zzbwy.zza;
        Intrinsics.j(this, "<this>");
        Intrinsics.j(buffer, "buffer");
        buffer.zzl(this.zzc, 0, i8);
    }

    public boolean zzk(int i7, @NotNull zzbwf other, int i8, int i9) {
        Intrinsics.j(other, "other");
        return other.zzl(0, this.zzc, 0, i9);
    }

    public boolean zzl(int i7, @NotNull byte[] other, int i8, int i9) {
        Intrinsics.j(other, "other");
        if (i7 < 0) {
            return false;
        }
        byte[] bArr = this.zzc;
        return i7 <= bArr.length - i9 && i8 >= 0 && i8 <= other.length - i9 && zzbvv.zzc(bArr, i7, other, i8, i9);
    }

    public final boolean zzm(@NotNull zzbwf prefix) {
        Intrinsics.j(prefix, "prefix");
        return zzk(0, prefix, 0, prefix.zzc.length);
    }

    @NotNull
    public final byte[] zzn() {
        return this.zzc;
    }

    @NotNull
    public byte[] zzo() {
        return this.zzc;
    }

    @NotNull
    public byte[] zzp() {
        byte[] bArr = this.zzc;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.i(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}
