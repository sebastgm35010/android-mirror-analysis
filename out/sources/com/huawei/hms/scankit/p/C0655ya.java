package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0655ya extends com.huawei.hms.scankit.aiscan.common.z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f44615e;

    C0655ya(float f7, float f8, float f9) {
        super(f7, f8);
        this.f44615e = f9;
    }

    boolean a(float f7, float f8, float f9) {
        if (Math.abs(f8 - c()) > f7 || Math.abs(f9 - b()) > f7) {
            return false;
        }
        float fAbs = Math.abs(f7 - this.f44615e);
        return fAbs <= 1.0f || fAbs <= this.f44615e;
    }

    C0655ya b(float f7, float f8, float f9) {
        return new C0655ya((b() + f8) / 2.0f, (c() + f7) / 2.0f, (this.f44615e + f9) / 2.0f);
    }
}
