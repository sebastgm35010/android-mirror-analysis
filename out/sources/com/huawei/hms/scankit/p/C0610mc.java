package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0610mc extends AbstractC0637tc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f44496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f44497b = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f44498c = {'/', ':', '+', '.'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char f44499d;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f44496a = cArr;
        f44499d = cArr[0];
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int i7;
        if (str.length() < 2) {
            StringBuilder sb = new StringBuilder();
            char c7 = f44499d;
            sb.append(c7);
            sb.append(str);
            sb.append(c7);
            str = sb.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f44496a;
            boolean zA = O.a(cArr, upperCase);
            boolean zA2 = O.a(cArr, upperCase2);
            char[] cArr2 = f44497b;
            boolean zA3 = O.a(cArr2, upperCase);
            boolean zA4 = O.a(cArr2, upperCase2);
            if (zA) {
                if (!zA2) {
                    throw new IllegalArgumentException("Invalid start/end guards: error contents");
                }
            } else if (!zA3) {
                if (zA2 || zA4) {
                    throw new IllegalArgumentException("Invalid start/end guards: error contents");
                }
                StringBuilder sb2 = new StringBuilder();
                char c8 = f44499d;
                sb2.append(c8);
                sb2.append(str);
                sb2.append(c8);
                str = sb2.toString();
            } else if (!zA4) {
                throw new IllegalArgumentException("Invalid start/end guards: error contents");
            }
        }
        int i8 = 20;
        for (int i9 = 1; i9 < str.length() - 1; i9++) {
            if (Character.isDigit(str.charAt(i9)) || str.charAt(i9) == '-' || str.charAt(i9) == '$') {
                i8 += 9;
            } else {
                if (!O.a(f44498c, str.charAt(i9))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i9) + '\'');
                }
                i8 += 10;
            }
        }
        boolean[] zArr = new boolean[i8 + (str.length() - 1)];
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i11));
            if (i11 == 0 || i11 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i12 = 0;
            while (true) {
                char[] cArr3 = O.f44119a;
                if (i12 >= cArr3.length) {
                    i7 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i12]) {
                    i7 = O.f44120b[i12];
                    break;
                }
                i12++;
            }
            int i13 = 0;
            int i14 = 0;
            boolean z6 = true;
            while (i13 < 7) {
                zArr[i10] = z6;
                i10++;
                if (((i7 >> (6 - i13)) & 1) == 0 || i14 == 1) {
                    z6 = !z6;
                    i13++;
                    i14 = 0;
                } else {
                    i14++;
                }
            }
            if (i11 < str.length() - 1) {
                zArr[i10] = false;
                i10++;
            }
        }
        return zArr;
    }
}
