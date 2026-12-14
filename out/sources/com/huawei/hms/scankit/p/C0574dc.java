package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0574dc implements InterfaceC0578ec {
    C0574dc() {
    }

    public int a() {
        return 4;
    }

    @Override // com.huawei.hms.scankit.p.InterfaceC0578ec
    public void a(C0582fc c0582fc) {
        StringBuilder sb = new StringBuilder();
        while (c0582fc.h()) {
            a(c0582fc.c(), sb);
            c0582fc.f44374f++;
            if (sb.length() >= 4) {
                c0582fc.a(a(sb, 0));
                sb.delete(0, 4);
                if (C0590hc.a(c0582fc.d(), c0582fc.f44374f, a()) != a()) {
                    c0582fc.b(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        a(c0582fc, sb);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:3:0x0001, B:9:0x000f, B:11:0x0025, B:22:0x0049, B:28:0x005a, B:30:0x0072, B:33:0x008a, B:32:0x0081, B:36:0x0091, B:38:0x0095, B:39:0x0098), top: B:42:0x0001 }] */
    private static void a(C0582fc c0582fc, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                c0582fc.b(0);
                return;
            }
            boolean z6 = true;
            if (length == 1) {
                c0582fc.k();
                int iA = c0582fc.g().a() - c0582fc.a();
                int iF = c0582fc.f();
                if (iF > iA) {
                    c0582fc.c(c0582fc.a() + 1);
                    iA = c0582fc.g().a() - c0582fc.a();
                }
                if (iF <= iA && iA <= 2) {
                    c0582fc.b(0);
                    return;
                }
            }
            if (length <= 4) {
                int i7 = length - 1;
                String strA = a(charSequence, 0);
                if (!(!c0582fc.h()) || i7 > 2) {
                    z6 = false;
                }
                if (i7 <= 2) {
                    c0582fc.c(c0582fc.a() + i7);
                    if (c0582fc.g().a() - c0582fc.a() >= 3) {
                        c0582fc.c(c0582fc.a() + strA.length());
                    } else if (z6) {
                        c0582fc.j();
                        c0582fc.f44374f -= i7;
                    }
                    c0582fc.a(strA);
                } else if (z6) {
                    c0582fc.j();
                    c0582fc.f44374f -= i7;
                } else {
                    c0582fc.a(strA);
                }
                c0582fc.b(0);
                return;
            }
            throw new IllegalStateException("Count must not exceed 4");
        } catch (Throwable th) {
            c0582fc.b(0);
            throw th;
        }
    }

    private static void a(char c7, StringBuilder sb) {
        if (c7 >= ' ' && c7 <= '?') {
            sb.append(c7);
        } else if (c7 >= '@' && c7 <= '^') {
            sb.append((char) (c7 - '@'));
        } else {
            C0590hc.a(c7);
            throw null;
        }
    }

    private static String a(CharSequence charSequence, int i7) {
        int length = charSequence.length() - i7;
        if (length != 0) {
            int iCharAt = (charSequence.charAt(i7) << 18) + ((length >= 2 ? charSequence.charAt(i7 + 1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(i7 + 2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(i7 + 3) : (char) 0);
            char c7 = (char) ((iCharAt >> 16) & 255);
            char c8 = (char) ((iCharAt >> 8) & 255);
            char c9 = (char) (iCharAt & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append(c7);
            if (length >= 2) {
                sb.append(c8);
            }
            if (length >= 3) {
                sb.append(c9);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
