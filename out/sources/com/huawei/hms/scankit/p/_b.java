package com.huawei.hms.scankit.p;

import androidx.core.view.InputDeviceCompat;

/* JADX INFO: loaded from: classes5.dex */
final class _b implements InterfaceC0578ec {
    _b() {
    }

    public int a() {
        return 5;
    }

    @Override // com.huawei.hms.scankit.p.InterfaceC0578ec
    public void a(C0582fc c0582fc) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (c0582fc.h()) {
            sb.append(c0582fc.c());
            c0582fc.f44374f++;
            if (C0590hc.a(c0582fc.d(), c0582fc.f44374f, a()) != a()) {
                c0582fc.b(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int iA = c0582fc.a() + length + 1;
        c0582fc.c(iA);
        boolean z6 = c0582fc.g().a() - iA > 0;
        if (c0582fc.h() || z6) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb.setCharAt(0, (char) ((length / 250) + 249));
                sb.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb.length();
        for (int i7 = 0; i7 < length2; i7++) {
            c0582fc.a(a(sb.charAt(i7), c0582fc.a() + 1));
        }
    }

    private static char a(char c7, int i7) {
        int i8 = c7 + ((i7 * 149) % 255) + 1;
        return i8 <= 255 ? (char) i8 : (char) (i8 + InputDeviceCompat.SOURCE_ANY);
    }
}
