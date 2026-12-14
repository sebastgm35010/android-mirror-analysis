package com.ta.utdid2.a.a;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    private static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f45778d;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f45779x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f45780y;

        private a() {
            this.f45778d = new int[256];
        }
    }

    public static byte[] a(byte[] bArr) {
        a aVarA;
        if (bArr == null || (aVarA = a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return a(bArr, aVarA);
    }

    private static a a(String str) {
        if (str == null) {
            return null;
        }
        a aVar = new a();
        for (int i7 = 0; i7 < 256; i7++) {
            aVar.f45778d[i7] = i7;
        }
        aVar.f45779x = 0;
        aVar.f45780y = 0;
        int length = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < 256; i9++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = aVar.f45778d;
                int i10 = iArr[i9];
                i8 = ((cCharAt + i10) + i8) % 256;
                iArr[i9] = iArr[i8];
                iArr[i8] = i10;
                length = (length + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    private static byte[] a(byte[] bArr, a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i7 = aVar.f45779x;
        int i8 = aVar.f45780y;
        for (int i9 = 0; i9 < bArr.length; i9++) {
            i7 = (i7 + 1) % 256;
            int[] iArr = aVar.f45778d;
            int i10 = iArr[i7];
            i8 = (i8 + i10) % 256;
            iArr[i7] = iArr[i8];
            iArr[i8] = i10;
            int i11 = (iArr[i7] + i10) % 256;
            bArr[i9] = (byte) (iArr[i11] ^ bArr[i9]);
        }
        aVar.f45779x = i7;
        aVar.f45780y = i8;
        return bArr;
    }
}
