package com.google.android.libraries.places.internal;

import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Locale;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbug {
    String zza;
    String zzb;
    int zzc = -1;

    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079 A[LOOP:3: B:33:0x005e->B:44:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0081 A[LOOP:2: B:25:0x004b->B:47:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1 A[LOOP:1: B:53:0x0094->B:57:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00a7 A[EDGE_INSN: B:83:0x00a7->B:58:0x00a7 BREAK  A[LOOP:1: B:53:0x0094->B:57:0x00a1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0091 A[SYNTHETIC] */
    private static InetAddress zzf(String str, int i7, int i8) {
        int i9;
        int i10;
        char cCharAt;
        int i11;
        int i12;
        int iZza;
        byte[] bArr = new byte[16];
        int i13 = 0;
        int i14 = 1;
        int i15 = -1;
        int i16 = -1;
        int i17 = 0;
        while (i14 < i8) {
            if (i17 == 16) {
                return null;
            }
            int i18 = i14 + 2;
            if (i18 <= i8 && str.regionMatches(i14, "::", i13, 2)) {
                if (i15 != -1) {
                    return null;
                }
                i17 += 2;
                if (i18 == i8) {
                    i15 = i17;
                    break;
                }
                i15 = i17;
                i16 = i18;
                i14 = i16;
                i11 = 0;
                while (i14 < i8) {
                    iZza = zzbui.zza(str.charAt(i14));
                    if (iZza == -1) {
                        break;
                        break;
                    }
                    i14++;
                    i11 = (i11 << 4) + iZza;
                }
                i12 = i14 - i16;
                if (i12 != 0) {
                }
                return null;
            }
            if (i17 != 0) {
                if (!str.regionMatches(i14, ":", i13, 1)) {
                    if (str.regionMatches(i14, FileUtils.FILE_EXTENSION_SEPARATOR, i13, 1)) {
                        int i19 = i17 - 2;
                        int i20 = i19;
                        while (i16 < i8) {
                            if (i20 != 16) {
                                if (i20 == i19) {
                                    i9 = i13;
                                    i10 = i16;
                                    while (i10 < i8) {
                                        cCharAt = str.charAt(i10);
                                        if (cCharAt < '0' || cCharAt > '9') {
                                            break;
                                        }
                                        if (i9 != 0) {
                                            i9 = ((i9 * 10) + cCharAt) - 48;
                                            if (i9 <= 255) {
                                                i10++;
                                            }
                                        } else if (i16 == i10) {
                                            i9 = 0;
                                            i9 = ((i9 * 10) + cCharAt) - 48;
                                            if (i9 <= 255) {
                                                i10++;
                                            }
                                        }
                                    }
                                    if (i10 - i16 != 0) {
                                        bArr[i20] = (byte) i9;
                                        i20++;
                                        i16 = i10;
                                        i13 = 0;
                                    }
                                } else if (str.charAt(i16) == '.') {
                                    i16++;
                                    i9 = i13;
                                    i10 = i16;
                                    while (i10 < i8) {
                                        cCharAt = str.charAt(i10);
                                        if (cCharAt < '0') {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (i10 - i16 != 0) {
                                        bArr[i20] = (byte) i9;
                                        i20++;
                                        i16 = i10;
                                        i13 = 0;
                                    }
                                }
                            }
                        }
                        if (i20 == i17 + 2) {
                            i17 += 2;
                            break;
                        }
                    }
                    return null;
                }
                i14++;
            }
            i16 = i14;
            i14 = i16;
            i11 = 0;
            while (i14 < i8) {
                iZza = zzbui.zza(str.charAt(i14));
                if (iZza == -1) {
                    break;
                }
                i14++;
                i11 = (i11 << 4) + iZza;
            }
            i12 = i14 - i16;
            if (i12 != 0 || i12 > 4) {
                return null;
            }
            int i21 = i17 + 1;
            bArr[i17] = (byte) ((i11 >>> 8) & 255);
            i17 += 2;
            bArr[i21] = (byte) (i11 & 255);
            i13 = 0;
        }
        if (i17 != 16) {
            if (i15 == -1) {
                return null;
            }
            int i22 = i17 - i15;
            System.arraycopy(bArr, i15, bArr, 16 - i22, i22);
            Arrays.fill(bArr, i15, (16 - i17) + i15, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.zza);
        sb.append("://");
        if (this.zzb.indexOf(58) != -1) {
            sb.append('[');
            sb.append(this.zzb);
            sb.append(']');
        } else {
            sb.append(this.zzb);
        }
        int iZza = zza();
        if (iZza != zzbui.zzb(this.zza)) {
            sb.append(':');
            sb.append(iZza);
        }
        return sb.toString();
    }

    final int zza() {
        int i7 = this.zzc;
        return i7 != -1 ? i7 : zzbui.zzb(this.zza);
    }

    public final zzbug zzb(String str) {
        int i7;
        String strSubstring;
        if (str == null) {
            throw new IllegalArgumentException("host == null");
        }
        int i8 = 0;
        int iCharCount = 0;
        while (true) {
            int length = str.length();
            i7 = -1;
            if (iCharCount >= length) {
                strSubstring = str.substring(0, length);
                break;
            }
            if (str.charAt(iCharCount) == '%') {
                zzbwb zzbwbVar = new zzbwb();
                zzbwbVar.zzt(str, 0, iCharCount);
                while (iCharCount < length) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt != 37) {
                        zzbwbVar.zzu(iCodePointAt);
                    } else {
                        int i9 = iCharCount + 2;
                        if (i9 < length) {
                            int iZza = zzbui.zza(str.charAt(iCharCount + 1));
                            int iZza2 = zzbui.zza(str.charAt(i9));
                            if (iZza != -1 && iZza2 != -1) {
                                zzbwbVar.zzm((iZza << 4) + iZza2);
                                iCharCount = i9;
                                iCodePointAt = 37;
                            }
                        }
                        iCodePointAt = 37;
                        zzbwbVar.zzu(iCodePointAt);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                strSubstring = zzbwbVar.zzi();
                break;
            }
            iCharCount++;
        }
        String strZzi = null;
        if (strSubstring.startsWith("[") && strSubstring.endsWith("]")) {
            InetAddress inetAddressZzf = zzf(strSubstring, 1, strSubstring.length() - 1);
            if (inetAddressZzf != null) {
                byte[] address = inetAddressZzf.getAddress();
                if (address.length != 16) {
                    throw new AssertionError();
                }
                int i10 = 0;
                int i11 = 0;
                while (i10 < address.length) {
                    int i12 = i10;
                    while (i12 < 16 && address[i12] == 0 && address[i12 + 1] == 0) {
                        i12 += 2;
                    }
                    int i13 = i12 - i10;
                    int i14 = i13 > i11 ? i13 : i11;
                    if (i13 > i11) {
                        i7 = i10;
                    }
                    i10 = i12 + 2;
                    i11 = i14;
                }
                zzbwb zzbwbVar2 = new zzbwb();
                while (i8 < address.length) {
                    if (i8 == i7) {
                        zzbwbVar2.zzm(58);
                        i8 += i11;
                        if (i8 == 16) {
                            zzbwbVar2.zzm(58);
                        }
                    } else {
                        if (i8 > 0) {
                            zzbwbVar2.zzm(58);
                        }
                        zzbwbVar2.zzo(((address[i8] & 255) << 8) | (address[i8 + 1] & 255));
                        i8 += 2;
                    }
                }
                strZzi = zzbwbVar2.zzi();
            }
        } else {
            try {
                String lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    while (true) {
                        if (i8 >= lowerCase.length()) {
                            strZzi = lowerCase;
                            break;
                        }
                        char cCharAt = lowerCase.charAt(i8);
                        if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                            break;
                            break;
                            break;
                        }
                        i8++;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (strZzi == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        this.zzb = strZzi;
        return this;
    }

    public final zzbug zzc(int i7) {
        if (i7 > 0 && i7 <= 65535) {
            this.zzc = i7;
            return this;
        }
        throw new IllegalArgumentException("unexpected port: " + i7);
    }

    public final zzbug zzd(String str) {
        this.zza = "https";
        return this;
    }

    public final zzbui zze() {
        if (this.zza == null) {
            throw new IllegalStateException("scheme == null");
        }
        if (this.zzb != null) {
            return new zzbui(this, null);
        }
        throw new IllegalStateException("host == null");
    }
}
