package com.google.android.libraries.navigation.internal.yl;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f40488a;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
            if (!property.matches("\\n|\\r(?:\\n)?")) {
                property = "\n";
            }
        } catch (SecurityException unused) {
        }
        f40488a = property;
    }

    static int d(String str, int i7) throws e {
        while (i7 < str.length()) {
            int i8 = i7 + 1;
            if (str.charAt(i7) != '%') {
                i7 = i8;
            } else {
                if (i8 >= str.length()) {
                    throw e.c("trailing unquoted '%' character", str, i7);
                }
                char cCharAt = str.charAt(i8);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i7;
                }
                i7 += 2;
            }
        }
        return -1;
    }

    public abstract int a(c cVar, int i7, String str, int i8, int i9, int i10) throws e;

    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1 A[LOOP:2: B:42:0x008e->B:47:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4 A[SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.yl.d
    public final void b(c cVar) throws e {
        int i7;
        char cCharAt;
        int i8;
        int i9;
        int i10;
        int i11;
        String strG = cVar.g();
        int iD = d(strG, 0);
        int i12 = 0;
        int i13 = -1;
        while (iD >= 0) {
            int i14 = iD + 1;
            int i15 = i14;
            int i16 = 0;
            while (true) {
                if (i15 >= strG.length()) {
                    throw e.c("unterminated parameter", strG, iD);
                }
                i7 = i15 + 1;
                cCharAt = strG.charAt(i15);
                char c7 = (char) (cCharAt - '0');
                if (c7 < '\n') {
                    i16 = (i16 * 10) + c7;
                    if (i16 >= 1000000) {
                        throw e.b("index too large", strG, iD, i7);
                    }
                    i15 = i7;
                }
            }
            if (cCharAt != '$') {
                if (cCharAt != '<') {
                    i8 = i12;
                    i12++;
                    i9 = i14;
                } else {
                    if (i13 == -1) {
                        throw e.b("invalid relative parameter", strG, iD, i7);
                    }
                    if (i7 == strG.length()) {
                        throw e.c("unterminated parameter", strG, iD);
                    }
                    i10 = i15 + 2;
                    i8 = i13;
                }
                i11 = i7 - 1;
                while (true) {
                    if (i11 < strG.length()) {
                        throw e.c("unterminated parameter", strG, iD);
                    }
                    if (((char) ((strG.charAt(i11) & (-33)) - 65)) < 26) {
                        break;
                    } else {
                        i11++;
                    }
                }
                iD = d(strG, a(cVar, i8, strG, iD, i9, i11));
                i12 = i12;
                i13 = i8;
            } else {
                if (i15 - i14 == 0) {
                    throw e.b("missing index", strG, iD, i7);
                }
                if (strG.charAt(i14) == '0') {
                    throw e.b("index has leading zero", strG, iD, i7);
                }
                int i17 = i16 - 1;
                if (i7 == strG.length()) {
                    throw e.c("unterminated parameter", strG, iD);
                }
                i10 = i15 + 2;
                i8 = i17;
            }
            i9 = i7;
            i7 = i10;
            i11 = i7 - 1;
            while (true) {
                if (i11 < strG.length()) {
                    throw e.c("unterminated parameter", strG, iD);
                }
                if (((char) ((strG.charAt(i11) & (-33)) - 65)) < 26) {
                    break;
                } else {
                    i11++;
                }
            }
            iD = d(strG, a(cVar, i8, strG, iD, i9, i11));
            i12 = i12;
            i13 = i8;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yl.d
    public final void c(StringBuilder sb, String str, int i7, int i8) {
        int i9 = i7;
        while (i7 < i8) {
            int i10 = i7 + 1;
            if (str.charAt(i7) == '%') {
                if (i10 == i8) {
                    break;
                }
                char cCharAt = str.charAt(i10);
                if (cCharAt == '%') {
                    sb.append((CharSequence) str, i9, i10);
                } else if (cCharAt == 'n') {
                    sb.append((CharSequence) str, i9, i7);
                    sb.append(f40488a);
                }
                i9 = i7 + 2;
                i7 = i9;
            }
            i7 = i10;
        }
        if (i9 < i8) {
            sb.append((CharSequence) str, i9, i8);
        }
    }
}
