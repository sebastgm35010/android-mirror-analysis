package com.huawei.secure.android.common.ssl.hostname;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f44898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char[] f44899g;

    public a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f44893a = name;
        this.f44894b = name.length();
    }

    private String a() {
        int i7;
        int i8;
        char c7;
        int i9 = this.f44895c;
        this.f44896d = i9;
        this.f44897e = i9;
        while (true) {
            int i10 = this.f44895c;
            if (i10 >= this.f44894b) {
                char[] cArr = this.f44899g;
                int i11 = this.f44896d;
                return new String(cArr, i11, this.f44897e - i11);
            }
            char[] cArr2 = this.f44899g;
            char c8 = cArr2[i10];
            if (c8 != ' ') {
                if (c8 != ';') {
                    if (c8 == '\\') {
                        int i12 = this.f44897e;
                        this.f44897e = i12 + 1;
                        cArr2[i12] = b();
                        this.f44895c++;
                    } else if (c8 != '+' && c8 != ',') {
                        int i13 = this.f44897e;
                        this.f44897e = i13 + 1;
                        cArr2[i13] = c8;
                        this.f44895c = i10 + 1;
                    }
                }
                int i14 = this.f44896d;
                return new String(cArr2, i14, this.f44897e - i14);
            }
            int i15 = this.f44897e;
            this.f44898f = i15;
            this.f44895c = i10 + 1;
            this.f44897e = i15 + 1;
            cArr2[i15] = ' ';
            while (true) {
                i7 = this.f44895c;
                i8 = this.f44894b;
                if (i7 >= i8) {
                    break;
                }
                char[] cArr3 = this.f44899g;
                if (cArr3[i7] != ' ') {
                    break;
                }
                int i16 = this.f44897e;
                this.f44897e = i16 + 1;
                cArr3[i16] = ' ';
                this.f44895c = i7 + 1;
            }
            if (i7 == i8 || (c7 = this.f44899g[i7]) == ',' || c7 == '+' || c7 == ';') {
                char[] cArr4 = this.f44899g;
                int i17 = this.f44896d;
                return new String(cArr4, i17, this.f44898f - i17);
            }
        }
    }

    private char b() {
        int i7 = this.f44895c + 1;
        this.f44895c = i7;
        if (i7 == this.f44894b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f44893a);
        }
        char c7 = this.f44899g[i7];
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
                        return c();
                }
        }
    }

    private char c() {
        int i7;
        int i8;
        int iA = a(this.f44895c);
        this.f44895c++;
        if (iA < 128) {
            return (char) iA;
        }
        if (iA < 192 || iA > 247) {
            return '?';
        }
        if (iA <= 223) {
            i7 = iA & 31;
            i8 = 1;
        } else if (iA <= 239) {
            i7 = iA & 15;
            i8 = 2;
        } else {
            i7 = iA & 7;
            i8 = 3;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f44895c;
            int i11 = i10 + 1;
            this.f44895c = i11;
            if (i11 == this.f44894b || this.f44899g[i11] != '\\') {
                return '?';
            }
            int i12 = i10 + 2;
            this.f44895c = i12;
            int iA2 = a(i12);
            this.f44895c++;
            if ((iA2 & PsExtractor.AUDIO_STREAM) != 128) {
                return '?';
            }
            i7 = (i7 << 6) + (iA2 & 63);
        }
        return (char) i7;
    }

    private String d() {
        char[] cArr;
        char c7;
        int i7 = this.f44895c;
        if (i7 + 4 >= this.f44894b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f44893a);
        }
        this.f44896d = i7;
        this.f44895c = i7 + 1;
        while (true) {
            int i8 = this.f44895c;
            if (i8 == this.f44894b || (c7 = (cArr = this.f44899g)[i8]) == '+' || c7 == ',' || c7 == ';') {
                this.f44897e = i8;
                break;
            }
            if (c7 == ' ') {
                this.f44897e = i8;
                this.f44895c = i8 + 1;
                while (true) {
                    int i9 = this.f44895c;
                    if (i9 >= this.f44894b || this.f44899g[i9] != ' ') {
                        break;
                    }
                    this.f44895c = i9 + 1;
                }
            } else {
                if (c7 >= 'A' && c7 <= 'F') {
                    cArr[i8] = (char) (c7 + ' ');
                }
                this.f44895c = i8 + 1;
            }
        }
        int i10 = this.f44897e;
        int i11 = this.f44896d;
        int i12 = i10 - i11;
        if (i12 < 5 || (i12 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f44893a);
        }
        int i13 = i12 / 2;
        byte[] bArr = new byte[i13];
        int i14 = i11 + 1;
        for (int i15 = 0; i15 < i13; i15++) {
            bArr[i15] = (byte) a(i14);
            i14 += 2;
        }
        return new String(this.f44899g, this.f44896d, i12);
    }

    private String e() {
        int i7;
        int i8;
        int i9;
        int i10;
        char c7;
        char c8;
        char c9;
        int i11;
        int i12;
        char c10;
        char c11;
        while (true) {
            i7 = this.f44895c;
            i8 = this.f44894b;
            if (i7 >= i8 || this.f44899g[i7] != ' ') {
                break;
            }
            this.f44895c = i7 + 1;
        }
        if (i7 == i8) {
            return null;
        }
        this.f44896d = i7;
        this.f44895c = i7 + 1;
        while (true) {
            i9 = this.f44895c;
            i10 = this.f44894b;
            if (i9 >= i10 || (c11 = this.f44899g[i9]) == '=' || c11 == ' ') {
                break;
            }
            this.f44895c = i9 + 1;
        }
        if (i9 >= i10) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f44893a);
        }
        this.f44897e = i9;
        if (this.f44899g[i9] == ' ') {
            while (true) {
                i11 = this.f44895c;
                i12 = this.f44894b;
                if (i11 >= i12 || (c10 = this.f44899g[i11]) == '=' || c10 != ' ') {
                    break;
                }
                this.f44895c = i11 + 1;
            }
            if (this.f44899g[i11] != '=' || i11 == i12) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f44893a);
            }
        }
        this.f44895c++;
        while (true) {
            int i13 = this.f44895c;
            if (i13 >= this.f44894b || this.f44899g[i13] != ' ') {
                break;
            }
            this.f44895c = i13 + 1;
        }
        int i14 = this.f44897e;
        int i15 = this.f44896d;
        if (i14 - i15 > 4) {
            char[] cArr = this.f44899g;
            if (cArr[i15 + 3] == '.' && (((c7 = cArr[i15]) == 'O' || c7 == 'o') && (((c8 = cArr[i15 + 1]) == 'I' || c8 == 'i') && ((c9 = cArr[i15 + 2]) == 'D' || c9 == 'd')))) {
                this.f44896d = i15 + 4;
            }
        }
        char[] cArr2 = this.f44899g;
        int i16 = this.f44896d;
        return new String(cArr2, i16, i14 - i16);
    }

    private String f() {
        int i7 = this.f44895c + 1;
        this.f44895c = i7;
        this.f44896d = i7;
        this.f44897e = i7;
        while (true) {
            int i8 = this.f44895c;
            if (i8 == this.f44894b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f44893a);
            }
            char[] cArr = this.f44899g;
            char c7 = cArr[i8];
            if (c7 == '\"') {
                this.f44895c = i8 + 1;
                while (true) {
                    int i9 = this.f44895c;
                    if (i9 >= this.f44894b || this.f44899g[i9] != ' ') {
                        break;
                    }
                    this.f44895c = i9 + 1;
                }
                char[] cArr2 = this.f44899g;
                int i10 = this.f44896d;
                return new String(cArr2, i10, this.f44897e - i10);
            }
            if (c7 == '\\') {
                cArr[this.f44897e] = b();
            } else {
                cArr[this.f44897e] = c7;
            }
            this.f44895c++;
            this.f44897e++;
        }
    }

    public List<String> b(String str) {
        String strF;
        this.f44895c = 0;
        this.f44896d = 0;
        this.f44897e = 0;
        this.f44898f = 0;
        this.f44899g = this.f44893a.toCharArray();
        List<String> listEmptyList = Collections.emptyList();
        String strE = e();
        if (strE == null) {
            return listEmptyList;
        }
        do {
            int i7 = this.f44895c;
            if (i7 < this.f44894b) {
                char c7 = this.f44899g[i7];
                if (c7 == '\"') {
                    strF = f();
                } else if (c7 == '#') {
                    strF = d();
                } else if (c7 != '+' && c7 != ',' && c7 != ';') {
                    strF = a();
                } else {
                    strF = "";
                }
                if (str.equalsIgnoreCase(strE)) {
                    if (listEmptyList.isEmpty()) {
                        listEmptyList = new ArrayList<>();
                    }
                    listEmptyList.add(strF);
                }
                int i8 = this.f44895c;
                if (i8 < this.f44894b) {
                    char c8 = this.f44899g[i8];
                    if (c8 != ',' && c8 != ';' && c8 != '+') {
                        throw new IllegalStateException("Malformed DN: " + this.f44893a);
                    }
                    this.f44895c = i8 + 1;
                    strE = e();
                }
            }
            return listEmptyList;
        } while (strE != null);
        throw new IllegalStateException("Malformed DN: " + this.f44893a);
    }

    private int a(int i7) {
        int i8;
        int i9;
        int i10 = i7 + 1;
        if (i10 < this.f44894b) {
            char[] cArr = this.f44899g;
            char c7 = cArr[i7];
            if (c7 >= '0' && c7 <= '9') {
                i8 = c7 - '0';
            } else if (c7 >= 'a' && c7 <= 'f') {
                i8 = c7 - 'W';
            } else {
                if (c7 < 'A' || c7 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.f44893a);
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
                    throw new IllegalStateException("Malformed DN: " + this.f44893a);
                }
                i9 = c8 - '7';
            }
            return (i8 << 4) + i9;
        }
        throw new IllegalStateException("Malformed DN: " + this.f44893a);
    }

    public String a(String str) {
        String strF;
        this.f44895c = 0;
        this.f44896d = 0;
        this.f44897e = 0;
        this.f44898f = 0;
        this.f44899g = this.f44893a.toCharArray();
        String strE = e();
        if (strE == null) {
            return null;
        }
        do {
            int i7 = this.f44895c;
            if (i7 == this.f44894b) {
                return null;
            }
            char c7 = this.f44899g[i7];
            if (c7 == '\"') {
                strF = f();
            } else if (c7 == '#') {
                strF = d();
            } else if (c7 != '+' && c7 != ',' && c7 != ';') {
                strF = a();
            } else {
                strF = "";
            }
            if (str.equalsIgnoreCase(strE)) {
                return strF;
            }
            int i8 = this.f44895c;
            if (i8 >= this.f44894b) {
                return null;
            }
            char c8 = this.f44899g[i8];
            if (c8 != ',' && c8 != ';' && c8 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f44893a);
            }
            this.f44895c = i8 + 1;
            strE = e();
        } while (strE != null);
        throw new IllegalStateException("Malformed DN: " + this.f44893a);
    }
}
