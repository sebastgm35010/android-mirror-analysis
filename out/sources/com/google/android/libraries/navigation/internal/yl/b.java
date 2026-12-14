package com.google.android.libraries.navigation.internal.yl;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f40484a = new b();

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.yl.f
    public final int a(c cVar, int i7, String str, int i8, int i9, int i10) throws e {
        com.google.android.libraries.navigation.internal.yg.c cVar2;
        com.google.android.libraries.navigation.internal.yg.c cVar3;
        com.google.android.libraries.navigation.internal.yk.c bVar;
        com.google.android.libraries.navigation.internal.yk.c aVar;
        char cCharAt = str.charAt(i10);
        int i11 = cCharAt & ' ';
        int i12 = 1;
        boolean z6 = i11 == 0;
        char c7 = ' ';
        int i13 = i9;
        if (i13 != i10 || z6) {
            int i14 = true != z6 ? 0 : 128;
            while (true) {
                if (i13 == i10) {
                    cVar2 = new com.google.android.libraries.navigation.internal.yg.c(i14, -1, -1);
                    break;
                }
                int i15 = i13 + 1;
                char cCharAt2 = str.charAt(i13);
                if (cCharAt2 < c7 || cCharAt2 > '0') {
                    if (cCharAt2 > '9') {
                        throw e.a("invalid flag", str, i13);
                    }
                    int i16 = cCharAt2 - '0';
                    while (true) {
                        if (i15 == i10) {
                            cVar3 = new com.google.android.libraries.navigation.internal.yg.c(i14, i16, -1);
                            break;
                        }
                        int i17 = i15 + 1;
                        char cCharAt3 = str.charAt(i15);
                        if (cCharAt3 == '.') {
                            cVar3 = new com.google.android.libraries.navigation.internal.yg.c(i14, i16, com.google.android.libraries.navigation.internal.yg.c.b(str, i17, i10));
                            break;
                        }
                        char c8 = (char) (cCharAt3 - '0');
                        if (c8 >= '\n') {
                            throw e.a("invalid width character", str, i15);
                        }
                        i16 = (i16 * 10) + c8;
                        if (i16 > 999999) {
                            throw e.b("width too large", str, i13, i10);
                        }
                        i15 = i17;
                        i12 = 1;
                    }
                    cVar2 = cVar3;
                    break;
                }
                int iA = com.google.android.libraries.navigation.internal.yg.c.a(cCharAt2);
                if (iA < 0) {
                    if (cCharAt2 != '.') {
                        throw e.a("invalid flag", str, i13);
                    }
                    cVar2 = new com.google.android.libraries.navigation.internal.yg.c(i14, -1, com.google.android.libraries.navigation.internal.yg.c.b(str, i15, i10));
                    break;
                }
                int i18 = 1 << iA;
                if ((i14 & i18) != 0) {
                    throw e.a("repeated flag", str, i13);
                }
                i14 |= i18;
                i13 = i15;
                c7 = ' ';
            }
        } else {
            cVar2 = com.google.android.libraries.navigation.internal.yg.c.f40346a;
        }
        com.google.android.libraries.navigation.internal.yg.b bVar2 = com.google.android.libraries.navigation.internal.yg.b.f40340k[com.google.android.libraries.navigation.internal.yg.b.a(cCharAt)];
        if (i11 == 0 && (bVar2 == null || (bVar2.f40344n & 128) == 0)) {
            bVar2 = null;
        }
        int i19 = i10 + 1;
        if (bVar2 != null) {
            if (!cVar2.e(bVar2.f40344n, bVar2.f40343m.f40357f)) {
                throw e.b("invalid format specifier", str, i8, i19);
            }
            Map map = com.google.android.libraries.navigation.internal.yk.e.f40482c;
            if (i7 >= 10 || !cVar2.c()) {
                aVar = new com.google.android.libraries.navigation.internal.yk.e(i7, bVar2, cVar2);
                bVar = aVar;
            } else {
                bVar = ((com.google.android.libraries.navigation.internal.yk.e[]) com.google.android.libraries.navigation.internal.yk.e.f40482c.get(bVar2))[i7];
            }
        } else if (cCharAt == 't' || cCharAt == 'T') {
            if (!cVar2.e(160, false)) {
                throw e.b("invalid format specification", str, i8, i19);
            }
            int i20 = i10 + 2;
            if (i20 > str.length()) {
                throw e.a("truncated format specifier", str, i8);
            }
            com.google.android.libraries.navigation.internal.yk.a aVar2 = (com.google.android.libraries.navigation.internal.yk.a) com.google.android.libraries.navigation.internal.yk.a.F.get(Character.valueOf(str.charAt(i19)));
            if (aVar2 == null) {
                throw e.a("illegal date/time conversion", str, i19);
            }
            bVar = new com.google.android.libraries.navigation.internal.yk.b(cVar2, i7, aVar2);
            i19 = i20;
        } else {
            if (cCharAt != 'h' && cCharAt != 'H') {
                throw e.b("invalid format specification", str, i8, i19);
            }
            if (!cVar2.e(160, false)) {
                throw e.b("invalid format specification", str, i8, i19);
            }
            aVar = new a(cVar2, i7);
            bVar = aVar;
        }
        int i21 = bVar.f40480a;
        if (i21 < 32) {
            cVar.f40486c |= i12 << i21;
        }
        cVar.f40487d = Math.max(cVar.f40487d, i21);
        cVar.b(i8, i19, bVar);
        return i19;
    }
}
