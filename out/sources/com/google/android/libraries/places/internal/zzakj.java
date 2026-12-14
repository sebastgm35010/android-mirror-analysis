package com.google.android.libraries.places.internal;

import com.google.android.exoplayer2.audio.WavUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class zzakj {
    /* JADX WARN: Code duplicated, block: B:14:0x0022 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0035  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x0024 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x006e A[SYNTHETIC] */
    public static String zza(String str, int i7) {
        int length;
        StringBuilder sb;
        char cCharAt;
        int iCodePointAt;
        int i8;
        int iCodePointAt2;
        int length2 = str.length();
        int iCharCount = 0;
        int i9 = 0;
        while (i9 != length2) {
            int i10 = i9 + 1;
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 <= '~') {
                if (cCharAt2 < ' ') {
                    if (cCharAt2 < 55296) {
                        if (cCharAt2 > 57343) {
                            iCodePointAt2 = Character.codePointAt(str, i9);
                            if (iCodePointAt2 < 65536 && (iCodePointAt2 & WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE) != 65534) {
                                i9 += 2;
                            }
                        } else if (cCharAt2 >= 64976 && (cCharAt2 <= 65007 || cCharAt2 >= 65534)) {
                        }
                        length = str.length();
                        sb = new StringBuilder(length);
                        while (iCharCount < length) {
                            cCharAt = str.charAt(iCharCount);
                            if (zzb(cCharAt)) {
                                sb.append(cCharAt);
                                iCharCount++;
                            } else {
                                iCodePointAt = Character.codePointAt(str, iCharCount);
                                if (true != zzb(iCodePointAt)) {
                                    i8 = 65533;
                                } else {
                                    i8 = iCodePointAt;
                                }
                                sb.appendCodePoint(i8);
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                        }
                        return sb.toString();
                    }
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != '\t' && cCharAt2 != '\f') {
                        length = str.length();
                        sb = new StringBuilder(length);
                        while (iCharCount < length) {
                            cCharAt = str.charAt(iCharCount);
                            if (zzb(cCharAt)) {
                                sb.append(cCharAt);
                                iCharCount++;
                            } else {
                                iCodePointAt = Character.codePointAt(str, iCharCount);
                                if (true != zzb(iCodePointAt)) {
                                    i8 = 65533;
                                } else {
                                    i8 = iCodePointAt;
                                }
                                sb.appendCodePoint(i8);
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                        }
                        return sb.toString();
                    }
                }
            } else if (cCharAt2 >= 55296 || cCharAt2 < 160) {
                if (cCharAt2 < 55296) {
                    if (cCharAt2 > 57343) {
                        iCodePointAt2 = Character.codePointAt(str, i9);
                        if (iCodePointAt2 < 65536) {
                        }
                    } else if (cCharAt2 >= 64976) {
                    }
                    length = str.length();
                    sb = new StringBuilder(length);
                    while (iCharCount < length) {
                        cCharAt = str.charAt(iCharCount);
                        if (zzb(cCharAt)) {
                            sb.append(cCharAt);
                            iCharCount++;
                        } else {
                            iCodePointAt = Character.codePointAt(str, iCharCount);
                            if (true != zzb(iCodePointAt)) {
                                i8 = 65533;
                            } else {
                                i8 = iCodePointAt;
                            }
                            sb.appendCodePoint(i8);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return sb.toString();
                }
                if (cCharAt2 != '\n') {
                    length = str.length();
                    sb = new StringBuilder(length);
                    while (iCharCount < length) {
                        cCharAt = str.charAt(iCharCount);
                        if (zzb(cCharAt)) {
                            sb.append(cCharAt);
                            iCharCount++;
                        } else {
                            iCodePointAt = Character.codePointAt(str, iCharCount);
                            if (true != zzb(iCodePointAt)) {
                                i8 = 65533;
                            } else {
                                i8 = iCodePointAt;
                            }
                            sb.appendCodePoint(i8);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return sb.toString();
                }
            }
            i9 = i10;
        }
        return str;
    }

    public static boolean zzb(int i7) {
        if (i7 <= 126) {
            return i7 >= 32 || i7 == 10 || i7 == 13 || i7 == 9 || i7 == 12;
        }
        if (i7 < 55296) {
            return i7 >= 160;
        }
        if (i7 < 64976) {
            return i7 > 57343;
        }
        return i7 > 65007 && (i7 & WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE) != 65534 && i7 <= 1114111;
    }
}
