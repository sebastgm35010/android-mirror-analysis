package com.google.android.libraries.places.internal;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes3.dex */
final class zzbta {
    private final String zza;
    private final int zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private char[] zzg;

    public zzbta(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.zza = name;
        this.zzb = name.length();
    }

    private final char zzb() {
        int i7;
        int i8;
        int i9 = this.zzc + 1;
        this.zzc = i9;
        if (i9 == this.zzb) {
            throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
        }
        char c7 = this.zzg[i9];
        if (c7 != ' ' && c7 != '%' && c7 != '\\' && c7 != '_' && c7 != '\"' && c7 != '#') {
            switch (c7) {
                default:
                    switch (c7) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            int iZzc = zzc(i9);
                            this.zzc++;
                            if (iZzc >= 128) {
                                if (iZzc < 192 || iZzc > 247) {
                                    iZzc = 63;
                                } else {
                                    if (iZzc <= 223) {
                                        i7 = iZzc & 31;
                                        i8 = 1;
                                    } else if (iZzc <= 239) {
                                        i7 = iZzc & 15;
                                        i8 = 2;
                                    } else {
                                        i7 = iZzc & 7;
                                        i8 = 3;
                                    }
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < i8) {
                                            int i11 = this.zzc;
                                            int i12 = i11 + 1;
                                            this.zzc = i12;
                                            if (i12 != this.zzb && this.zzg[i12] == '\\') {
                                                int i13 = i11 + 2;
                                                this.zzc = i13;
                                                int iZzc2 = zzc(i13);
                                                this.zzc++;
                                                if ((iZzc2 & PsExtractor.AUDIO_STREAM) == 128) {
                                                    i7 = (i7 << 6) + (iZzc2 & 63);
                                                    i10++;
                                                }
                                            }
                                            iZzc = 63;
                                        } else {
                                            iZzc = (char) i7;
                                        }
                                    }
                                }
                            }
                            return (char) iZzc;
                    }
                case '*':
                case '+':
                case ',':
                    return c7;
            }
        }
        return c7;
    }

    private final int zzc(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        if (i10 >= this.zzb) {
            throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
        }
        char[] cArr = this.zzg;
        char c7 = cArr[i7];
        if (c7 >= '0' && c7 <= '9') {
            i8 = c7 - '0';
        } else if (c7 >= 'a' && c7 <= 'f') {
            i8 = c7 - 'W';
        } else {
            if (c7 < 'A' || c7 > 'F') {
                throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
            }
            i8 = c7 - '7';
        }
        char c8 = cArr[i10];
        if (c8 >= '0' && c8 <= '9') {
            i9 = c8 - '0';
        } else if (c8 >= 'a' && c8 <= 'f') {
            i9 = c8 - 'W';
        } else {
            if (c8 < 'A' || c8 > 'F') {
                throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
            }
            i9 = c8 - '7';
        }
        return (i8 << 4) + i9;
    }

    private final String zzd() {
        int i7;
        int i8;
        int i9;
        int i10;
        char c7;
        char c8;
        char c9;
        int i11;
        char c10;
        char c11;
        while (true) {
            i7 = this.zzc;
            i8 = this.zzb;
            if (i7 >= i8 || this.zzg[i7] != ' ') {
                break;
            }
            this.zzc = i7 + 1;
        }
        if (i7 == i8) {
            return null;
        }
        this.zzd = i7;
        this.zzc = i7 + 1;
        while (true) {
            i9 = this.zzc;
            i10 = this.zzb;
            if (i9 >= i10 || (c11 = this.zzg[i9]) == '=' || c11 == ' ') {
                break;
            }
            this.zzc = i9 + 1;
        }
        if (i9 >= i10) {
            throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
        }
        this.zze = i9;
        if (this.zzg[i9] == ' ') {
            while (true) {
                i9 = this.zzc;
                i11 = this.zzb;
                if (i9 >= i11 || (c10 = this.zzg[i9]) == '=' || c10 != ' ') {
                    break;
                }
                this.zzc = i9 + 1;
            }
            if (this.zzg[i9] != '=' || i9 == i11) {
                throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
            }
        }
        this.zzc = i9 + 1;
        while (true) {
            int i12 = this.zzc;
            if (i12 >= this.zzb || this.zzg[i12] != ' ') {
                break;
            }
            this.zzc = i12 + 1;
        }
        int i13 = this.zze;
        int i14 = this.zzd;
        if (i13 - i14 > 4) {
            char[] cArr = this.zzg;
            if (cArr[i14 + 3] == '.' && (((c7 = cArr[i14]) == 'O' || c7 == 'o') && (((c8 = cArr[i14 + 1]) == 'I' || c8 == 'i') && ((c9 = cArr[i14 + 2]) == 'D' || c9 == 'd')))) {
                i14 += 4;
                this.zzd = i14;
            }
        }
        return new String(this.zzg, i14, i13 - i14);
    }

    public final String zza(String str) {
        String str2;
        char[] cArr;
        char c7;
        int i7;
        int i8;
        char c8;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = this.zza.toCharArray();
        String strZzd = zzd();
        if (strZzd == null) {
            return null;
        }
        do {
            int i9 = this.zzc;
            int i10 = this.zzb;
            if (i9 == i10) {
                return null;
            }
            char c9 = this.zzg[i9];
            if (c9 == '\"') {
                int i11 = i9 + 1;
                this.zzc = i11;
                this.zzd = i11;
                this.zze = i11;
                while (true) {
                    int i12 = this.zzc;
                    if (i12 == this.zzb) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
                    }
                    char[] cArr2 = this.zzg;
                    char c10 = cArr2[i12];
                    if (c10 == '\"') {
                        this.zzc = i12 + 1;
                        while (true) {
                            int i13 = this.zzc;
                            if (i13 >= this.zzb || this.zzg[i13] != ' ') {
                                break;
                            }
                            this.zzc = i13 + 1;
                        }
                        char[] cArr3 = this.zzg;
                        int i14 = this.zzd;
                        str2 = new String(cArr3, i14, this.zze - i14);
                        break;
                    }
                    if (c10 == '\\') {
                        cArr2[this.zze] = zzb();
                    } else {
                        cArr2[this.zze] = c10;
                    }
                    this.zzc++;
                    this.zze++;
                }
            } else if (c9 != '#') {
                if (c9 == '+' || c9 == ',' || c9 == ';') {
                    str2 = "";
                } else {
                    this.zzd = i9;
                    this.zze = i9;
                    while (true) {
                        int i15 = this.zzc;
                        if (i15 >= this.zzb) {
                            char[] cArr4 = this.zzg;
                            int i16 = this.zzd;
                            str2 = new String(cArr4, i16, this.zze - i16);
                            break;
                        }
                        char[] cArr5 = this.zzg;
                        char c11 = cArr5[i15];
                        if (c11 != ' ') {
                            if (c11 != ';') {
                                if (c11 == '\\') {
                                    int i17 = this.zze;
                                    this.zze = i17 + 1;
                                    cArr5[i17] = zzb();
                                    this.zzc++;
                                } else if (c11 != '+' && c11 != ',') {
                                    int i18 = this.zze;
                                    this.zze = i18 + 1;
                                    cArr5[i18] = c11;
                                    this.zzc = i15 + 1;
                                }
                            }
                            int i19 = this.zzd;
                            str2 = new String(cArr5, i19, this.zze - i19);
                            break;
                        }
                        int i20 = this.zze;
                        this.zzf = i20;
                        this.zzc = i15 + 1;
                        this.zze = i20 + 1;
                        cArr5[i20] = ' ';
                        while (true) {
                            i7 = this.zzc;
                            i8 = this.zzb;
                            if (i7 >= i8) {
                                break;
                            }
                            char[] cArr6 = this.zzg;
                            if (cArr6[i7] != ' ') {
                                break;
                            }
                            int i21 = this.zze;
                            this.zze = i21 + 1;
                            cArr6[i21] = ' ';
                            this.zzc = i7 + 1;
                        }
                        if (i7 == i8 || (c8 = this.zzg[i7]) == ',' || c8 == '+' || c8 == ';') {
                            char[] cArr7 = this.zzg;
                            int i22 = this.zzd;
                            str2 = new String(cArr7, i22, this.zzf - i22);
                            break;
                        }
                    }
                }
            } else {
                if (i9 + 4 >= i10) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
                }
                this.zzd = i9;
                this.zzc = i9 + 1;
                while (true) {
                    int i23 = this.zzc;
                    if (i23 == this.zzb || (c7 = (cArr = this.zzg)[i23]) == '+' || c7 == ',' || c7 == ';') {
                        this.zze = i23;
                        break;
                    }
                    int i24 = i23 + 1;
                    if (c7 == ' ') {
                        this.zze = i23;
                        this.zzc = i24;
                        while (true) {
                            int i25 = this.zzc;
                            if (i25 >= this.zzb || this.zzg[i25] != ' ') {
                                break;
                            }
                            this.zzc = i25 + 1;
                        }
                    } else {
                        if (c7 >= 'A' && c7 <= 'F') {
                            cArr[i23] = (char) (c7 + ' ');
                        }
                        this.zzc = i24;
                    }
                }
                int i26 = this.zze;
                int i27 = this.zzd;
                int i28 = i26 - i27;
                if (i28 < 5 || (i28 & 1) == 0) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(this.zza)));
                }
                int i29 = i28 >> 1;
                byte[] bArr = new byte[i29];
                int i30 = i27 + 1;
                int i31 = 0;
                while (i31 < i29) {
                    bArr[i31] = (byte) zzc(i30);
                    i31++;
                    i30 += 2;
                }
                str2 = new String(this.zzg, this.zzd, i28);
            }
            if (V6Worldview.CHINA.equalsIgnoreCase(strZzd)) {
                return str2;
            }
            int i32 = this.zzc;
            if (i32 >= this.zzb) {
                return null;
            }
            char c12 = this.zzg[i32];
            if (c12 != ',' && c12 != ';' && c12 != '+') {
                throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
            }
            this.zzc = i32 + 1;
            strZzd = zzd();
        } while (strZzd != null);
        throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(this.zza)));
    }
}
