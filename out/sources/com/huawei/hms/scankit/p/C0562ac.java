package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0562ac implements InterfaceC0578ec {
    C0562ac() {
    }

    static void b(C0582fc c0582fc, StringBuilder sb) {
        c0582fc.a(a(sb, 0));
        sb.delete(0, 3);
    }

    public int a() {
        return 1;
    }

    @Override // com.huawei.hms.scankit.p.InterfaceC0578ec
    public void a(C0582fc c0582fc) {
        StringBuilder sb = new StringBuilder();
        while (c0582fc.h()) {
            char c7 = c0582fc.c();
            c0582fc.f44374f++;
            int iA = a(c7, sb);
            int iA2 = c0582fc.a() + ((sb.length() / 3) * 2);
            c0582fc.c(iA2);
            int iA3 = c0582fc.g().a() - iA2;
            if (!c0582fc.h()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (iA3 < 2 || iA3 > 2)) {
                    iA = a(c0582fc, sb, sb2, iA);
                }
                while (sb.length() % 3 == 1 && ((iA <= 3 && iA3 != 1) || iA > 3)) {
                    iA = a(c0582fc, sb, sb2, iA);
                }
                break;
            }
            if (sb.length() % 3 == 0 && C0590hc.a(c0582fc.d(), c0582fc.f44374f, a()) != a()) {
                c0582fc.b(0);
                break;
            }
        }
        a(c0582fc, sb);
    }

    private int a(C0582fc c0582fc, StringBuilder sb, StringBuilder sb2, int i7) {
        int length = sb.length();
        sb.delete(length - i7, length);
        c0582fc.f44374f--;
        int iA = a(c0582fc.c(), sb2);
        c0582fc.j();
        return iA;
    }

    void a(C0582fc c0582fc, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int iA = c0582fc.a() + length;
        c0582fc.c(iA);
        int iA2 = c0582fc.g().a() - iA;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                b(c0582fc, sb);
            }
            if (c0582fc.h()) {
                c0582fc.a((char) 254);
            }
        } else if (iA2 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                b(c0582fc, sb);
            }
            if (c0582fc.h()) {
                c0582fc.a((char) 254);
            }
            c0582fc.f44374f--;
        } else if (length2 == 0) {
            while (sb.length() >= 3) {
                b(c0582fc, sb);
            }
            if (iA2 > 0 || c0582fc.h()) {
                c0582fc.a((char) 254);
            }
        } else {
            try {
                throw new IllegalStateException("Unexpected case. Please report!");
            } catch (Exception unused) {
                com.huawei.hms.scankit.util.a.b("exception", "Exception");
            }
        }
        c0582fc.b(0);
    }

    int a(char c7, StringBuilder sb) {
        if (c7 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c7 >= '0' && c7 <= '9') {
            sb.append((char) (c7 - ','));
            return 1;
        }
        if (c7 >= 'A' && c7 <= 'Z') {
            sb.append((char) (c7 - '3'));
            return 1;
        }
        if (c7 < ' ') {
            sb.append((char) 0);
            sb.append(c7);
            return 2;
        }
        if (c7 >= '!' && c7 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c7 - '!'));
            return 2;
        }
        if (c7 >= ':' && c7 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c7 - '+'));
            return 2;
        }
        if (c7 >= '[' && c7 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c7 - 'E'));
            return 2;
        }
        if (c7 >= '`' && c7 <= 127) {
            sb.append((char) 2);
            sb.append((char) (c7 - '`'));
            return 2;
        }
        sb.append("\u0001\u001e");
        return a((char) (c7 - 128), sb) + 2;
    }

    private static String a(CharSequence charSequence, int i7) {
        int iCharAt = (charSequence.charAt(i7) * 1600) + (charSequence.charAt(i7 + 1) * '(') + charSequence.charAt(i7 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }
}
