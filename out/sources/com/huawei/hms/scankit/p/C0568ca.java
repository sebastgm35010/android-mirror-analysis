package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0568ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44334a = {1, 1, 2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0560aa f44335b = new C0560aa();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0564ba f44336c = new C0564ba();

    C0568ca() {
    }

    com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, int i8) throws C0546a {
        int[] iArrA = AbstractC0572da.a(c0650x, i8, false, f44334a);
        try {
            return this.f44336c.a(i7, c0650x, iArrA);
        } catch (C0546a unused) {
            return this.f44335b.a(i7, c0650x, iArrA);
        }
    }
}
