package com.squareup.okhttp.internal.tls;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes7.dex */
final class DistinguishedNameParser {
    private int beg;
    private char[] chars;
    private int cur;
    private final String dn;
    private int end;
    private final int length;
    private int pos;

    public DistinguishedNameParser(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.dn = name;
        this.length = name.length();
    }

    private String escapedAV() {
        int i7;
        int i8;
        char c7;
        int i9 = this.pos;
        this.beg = i9;
        this.end = i9;
        while (true) {
            int i10 = this.pos;
            if (i10 >= this.length) {
                char[] cArr = this.chars;
                int i11 = this.beg;
                return new String(cArr, i11, this.end - i11);
            }
            char[] cArr2 = this.chars;
            char c8 = cArr2[i10];
            if (c8 != ' ') {
                if (c8 != ';') {
                    if (c8 == '\\') {
                        int i12 = this.end;
                        this.end = i12 + 1;
                        cArr2[i12] = getEscaped();
                        this.pos++;
                    } else if (c8 != '+' && c8 != ',') {
                        int i13 = this.end;
                        this.end = i13 + 1;
                        cArr2[i13] = c8;
                        this.pos = i10 + 1;
                    }
                }
                int i14 = this.beg;
                return new String(cArr2, i14, this.end - i14);
            }
            int i15 = this.end;
            this.cur = i15;
            this.pos = i10 + 1;
            this.end = i15 + 1;
            cArr2[i15] = ' ';
            while (true) {
                i7 = this.pos;
                i8 = this.length;
                if (i7 >= i8) {
                    break;
                }
                char[] cArr3 = this.chars;
                if (cArr3[i7] != ' ') {
                    break;
                }
                int i16 = this.end;
                this.end = i16 + 1;
                cArr3[i16] = ' ';
                this.pos = i7 + 1;
            }
            if (i7 == i8 || (c7 = this.chars[i7]) == ',' || c7 == '+' || c7 == ';') {
                char[] cArr4 = this.chars;
                int i17 = this.beg;
                return new String(cArr4, i17, this.cur - i17);
            }
        }
    }

    private int getByte(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        if (i10 >= this.length) {
            throw new IllegalStateException("Malformed DN: " + this.dn);
        }
        char[] cArr = this.chars;
        char c7 = cArr[i7];
        if (c7 >= '0' && c7 <= '9') {
            i8 = c7 - '0';
        } else if (c7 >= 'a' && c7 <= 'f') {
            i8 = c7 - 'W';
        } else {
            if (c7 < 'A' || c7 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.dn);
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
                throw new IllegalStateException("Malformed DN: " + this.dn);
            }
            i9 = c8 - '7';
        }
        return (i8 << 4) + i9;
    }

    private char getEscaped() {
        int i7 = this.pos + 1;
        this.pos = i7;
        if (i7 == this.length) {
            throw new IllegalStateException("Unexpected end of DN: " + this.dn);
        }
        char c7 = this.chars[i7];
        if (c7 == ' ' || c7 == '%' || c7 == '\\' || c7 == '_' || c7 == '\"' || c7 == '#') {
            return c7;
        }
        switch (c7) {
            case '*':
            case '+':
            case ',':
                return c7;
            default:
                switch (c7) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c7;
                    default:
                        return getUTF8();
                }
        }
    }

    private char getUTF8() {
        int i7;
        int i8;
        int i9 = getByte(this.pos);
        this.pos++;
        if (i9 < 128) {
            return (char) i9;
        }
        if (i9 < 192 || i9 > 247) {
            return '?';
        }
        if (i9 <= 223) {
            i7 = i9 & 31;
            i8 = 1;
        } else if (i9 <= 239) {
            i7 = i9 & 15;
            i8 = 2;
        } else {
            i7 = i9 & 7;
            i8 = 3;
        }
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = this.pos;
            int i12 = i11 + 1;
            this.pos = i12;
            if (i12 == this.length || this.chars[i12] != '\\') {
                return '?';
            }
            int i13 = i11 + 2;
            this.pos = i13;
            int i14 = getByte(i13);
            this.pos++;
            if ((i14 & PsExtractor.AUDIO_STREAM) != 128) {
                return '?';
            }
            i7 = (i7 << 6) + (i14 & 63);
        }
        return (char) i7;
    }

    private String hexAV() {
        char[] cArr;
        char c7;
        int i7 = this.pos;
        if (i7 + 4 >= this.length) {
            throw new IllegalStateException("Unexpected end of DN: " + this.dn);
        }
        this.beg = i7;
        this.pos = i7 + 1;
        while (true) {
            int i8 = this.pos;
            if (i8 == this.length || (c7 = (cArr = this.chars)[i8]) == '+' || c7 == ',' || c7 == ';') {
                this.end = i8;
                break;
            }
            if (c7 == ' ') {
                this.end = i8;
                this.pos = i8 + 1;
                while (true) {
                    int i9 = this.pos;
                    if (i9 >= this.length || this.chars[i9] != ' ') {
                        break;
                    }
                    this.pos = i9 + 1;
                }
            } else {
                if (c7 >= 'A' && c7 <= 'F') {
                    cArr[i8] = (char) (c7 + ' ');
                }
                this.pos = i8 + 1;
            }
        }
        int i10 = this.end;
        int i11 = this.beg;
        int i12 = i10 - i11;
        if (i12 < 5 || (i12 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.dn);
        }
        int i13 = i12 / 2;
        byte[] bArr = new byte[i13];
        int i14 = i11 + 1;
        for (int i15 = 0; i15 < i13; i15++) {
            bArr[i15] = (byte) getByte(i14);
            i14 += 2;
        }
        return new String(this.chars, this.beg, i12);
    }

    private String nextAT() {
        int i7;
        int i8;
        int i9;
        int i10;
        char c7;
        int i11;
        int i12;
        char c8;
        char c9;
        while (true) {
            i7 = this.pos;
            i8 = this.length;
            if (i7 >= i8 || this.chars[i7] != ' ') {
                break;
            }
            this.pos = i7 + 1;
        }
        if (i7 == i8) {
            return null;
        }
        this.beg = i7;
        this.pos = i7 + 1;
        while (true) {
            i9 = this.pos;
            i10 = this.length;
            if (i9 >= i10 || (c9 = this.chars[i9]) == '=' || c9 == ' ') {
                break;
            }
            this.pos = i9 + 1;
        }
        if (i9 >= i10) {
            throw new IllegalStateException("Unexpected end of DN: " + this.dn);
        }
        this.end = i9;
        if (this.chars[i9] == ' ') {
            while (true) {
                i11 = this.pos;
                i12 = this.length;
                if (i11 >= i12 || (c8 = this.chars[i11]) == '=' || c8 != ' ') {
                    break;
                }
                this.pos = i11 + 1;
            }
            if (this.chars[i11] != '=' || i11 == i12) {
                throw new IllegalStateException("Unexpected end of DN: " + this.dn);
            }
        }
        this.pos++;
        while (true) {
            int i13 = this.pos;
            if (i13 >= this.length || this.chars[i13] != ' ') {
                break;
            }
            this.pos = i13 + 1;
        }
        int i14 = this.end;
        int i15 = this.beg;
        if (i14 - i15 > 4) {
            char[] cArr = this.chars;
            if (cArr[i15 + 3] == '.' && (((c7 = cArr[i15]) == 'O' || c7 == 'o') && ((cArr[i15 + 1] == 'I' || cArr[i15 + 1] == 'i') && (cArr[i15 + 2] == 'D' || cArr[i15 + 2] == 'd')))) {
                this.beg = i15 + 4;
            }
        }
        char[] cArr2 = this.chars;
        int i16 = this.beg;
        return new String(cArr2, i16, i14 - i16);
    }

    private String quotedAV() {
        int i7 = this.pos + 1;
        this.pos = i7;
        this.beg = i7;
        this.end = i7;
        while (true) {
            int i8 = this.pos;
            if (i8 == this.length) {
                throw new IllegalStateException("Unexpected end of DN: " + this.dn);
            }
            char[] cArr = this.chars;
            char c7 = cArr[i8];
            if (c7 == '\"') {
                this.pos = i8 + 1;
                while (true) {
                    int i9 = this.pos;
                    if (i9 >= this.length || this.chars[i9] != ' ') {
                        break;
                    }
                    this.pos = i9 + 1;
                }
                char[] cArr2 = this.chars;
                int i10 = this.beg;
                return new String(cArr2, i10, this.end - i10);
            }
            if (c7 == '\\') {
                cArr[this.end] = getEscaped();
            } else {
                cArr[this.end] = c7;
            }
            this.pos++;
            this.end++;
        }
    }

    public String findMostSpecific(String str) {
        String strQuotedAV;
        this.pos = 0;
        this.beg = 0;
        this.end = 0;
        this.cur = 0;
        this.chars = this.dn.toCharArray();
        String strNextAT = nextAT();
        if (strNextAT == null) {
            return null;
        }
        do {
            int i7 = this.pos;
            if (i7 == this.length) {
                return null;
            }
            char c7 = this.chars[i7];
            if (c7 == '\"') {
                strQuotedAV = quotedAV();
            } else if (c7 != '#') {
                strQuotedAV = (c7 == '+' || c7 == ',' || c7 == ';') ? "" : escapedAV();
            } else {
                strQuotedAV = hexAV();
            }
            if (str.equalsIgnoreCase(strNextAT)) {
                return strQuotedAV;
            }
            int i8 = this.pos;
            if (i8 >= this.length) {
                return null;
            }
            char c8 = this.chars[i8];
            if (c8 != ',' && c8 != ';' && c8 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.dn);
            }
            this.pos = i8 + 1;
            strNextAT = nextAT();
        } while (strNextAT != null);
        throw new IllegalStateException("Malformed DN: " + this.dn);
    }
}
