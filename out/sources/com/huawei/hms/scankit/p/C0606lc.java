package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0606lc extends C0562ac {
    C0606lc() {
    }

    @Override // com.huawei.hms.scankit.p.C0562ac
    public int a() {
        return 3;
    }

    @Override // com.huawei.hms.scankit.p.C0562ac, com.huawei.hms.scankit.p.InterfaceC0578ec
    public void a(C0582fc c0582fc) {
        StringBuilder sb = new StringBuilder();
        while (c0582fc.h()) {
            char c7 = c0582fc.c();
            c0582fc.f44374f++;
            a(c7, sb);
            if (sb.length() % 3 == 0) {
                C0562ac.b(c0582fc, sb);
                if (C0590hc.a(c0582fc.d(), c0582fc.f44374f, a()) != a()) {
                    c0582fc.b(0);
                    break;
                }
            }
        }
        a(c0582fc, sb);
    }

    @Override // com.huawei.hms.scankit.p.C0562ac
    int a(char c7, StringBuilder sb) {
        if (c7 == '\r') {
            sb.append((char) 0);
        } else if (c7 == ' ') {
            sb.append((char) 3);
        } else if (c7 == '*') {
            sb.append((char) 1);
        } else if (c7 == '>') {
            sb.append((char) 2);
        } else if (c7 >= '0' && c7 <= '9') {
            sb.append((char) (c7 - ','));
        } else if (c7 >= 'A' && c7 <= 'Z') {
            sb.append((char) (c7 - '3'));
        } else {
            C0590hc.a(c7);
            throw null;
        }
        return 1;
    }

    @Override // com.huawei.hms.scankit.p.C0562ac
    void a(C0582fc c0582fc, StringBuilder sb) {
        c0582fc.k();
        int iA = c0582fc.g().a() - c0582fc.a();
        c0582fc.f44374f -= sb.length();
        if (c0582fc.f() > 1 || iA > 1 || c0582fc.f() != iA) {
            c0582fc.a((char) 254);
        }
        if (c0582fc.e() < 0) {
            c0582fc.b(0);
        }
    }
}
