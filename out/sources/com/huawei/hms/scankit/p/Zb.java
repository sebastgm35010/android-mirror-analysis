package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class Zb implements InterfaceC0578ec {
    Zb() {
    }

    public int a() {
        return 0;
    }

    @Override // com.huawei.hms.scankit.p.InterfaceC0578ec
    public void a(C0582fc c0582fc) {
        if (C0590hc.a(c0582fc.d(), c0582fc.f44374f) >= 2) {
            c0582fc.a(a(c0582fc.d().charAt(c0582fc.f44374f), c0582fc.d().charAt(c0582fc.f44374f + 1)));
            c0582fc.f44374f += 2;
            return;
        }
        char c7 = c0582fc.c();
        int iA = C0590hc.a(c0582fc.d(), c0582fc.f44374f, a());
        if (iA == a()) {
            if (!C0590hc.c(c7)) {
                c0582fc.a((char) (c7 + 1));
                c0582fc.f44374f++;
                return;
            } else {
                c0582fc.a((char) 235);
                c0582fc.a((char) (c7 - 127));
                c0582fc.f44374f++;
                return;
            }
        }
        if (iA == 1) {
            c0582fc.a((char) 230);
            c0582fc.b(1);
            return;
        }
        if (iA == 2) {
            c0582fc.a((char) 239);
            c0582fc.b(2);
            return;
        }
        if (iA == 3) {
            c0582fc.a((char) 238);
            c0582fc.b(3);
            return;
        }
        if (iA == 4) {
            c0582fc.a((char) 240);
            c0582fc.b(4);
        } else if (iA == 5) {
            c0582fc.a((char) 231);
            c0582fc.b(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iA);
        }
    }

    private static char a(char c7, char c8) {
        if (C0590hc.b(c7) && C0590hc.b(c8)) {
            return (char) (((c7 - '0') * 10) + (c8 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c7 + c8);
    }
}
