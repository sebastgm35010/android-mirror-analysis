package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0588ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0654y f44385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.z f44386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.z f44387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.z f44388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.z f44389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f44390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f44391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f44392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f44393i;

    C0588ha(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, com.huawei.hms.scankit.aiscan.common.z zVar3, com.huawei.hms.scankit.aiscan.common.z zVar4) throws C0546a {
        boolean z6 = zVar == null || zVar2 == null;
        boolean z7 = zVar3 == null || zVar4 == null;
        if (z6 && z7) {
            throw C0546a.a();
        }
        if (z6) {
            zVar = new com.huawei.hms.scankit.aiscan.common.z(0.0f, zVar3.c());
            zVar2 = new com.huawei.hms.scankit.aiscan.common.z(0.0f, zVar4.c());
        } else if (z7) {
            zVar3 = new com.huawei.hms.scankit.aiscan.common.z(c0654y.d() - 1, zVar.c());
            zVar4 = new com.huawei.hms.scankit.aiscan.common.z(c0654y.d() - 1, zVar2.c());
        }
        this.f44385a = c0654y;
        this.f44386b = zVar;
        this.f44387c = zVar2;
        this.f44388d = zVar3;
        this.f44389e = zVar4;
        this.f44390f = (int) Math.min(zVar.b(), zVar2.b());
        this.f44391g = (int) Math.max(zVar3.b(), zVar4.b());
        this.f44392h = (int) Math.min(zVar.c(), zVar3.c());
        this.f44393i = (int) Math.max(zVar2.c(), zVar4.c());
    }

    static C0588ha a(C0588ha c0588ha, C0588ha c0588ha2) throws C0546a {
        if (c0588ha == null) {
            return c0588ha2;
        }
        return c0588ha2 == null ? c0588ha : new C0588ha(c0588ha.f44385a, c0588ha.f44386b, c0588ha.f44387c, c0588ha2.f44388d, c0588ha2.f44389e);
    }

    com.huawei.hms.scankit.aiscan.common.z b() {
        return this.f44389e;
    }

    int c() {
        return this.f44391g;
    }

    int d() {
        return this.f44393i;
    }

    int e() {
        return this.f44390f;
    }

    int f() {
        return this.f44392h;
    }

    com.huawei.hms.scankit.aiscan.common.z g() {
        return this.f44386b;
    }

    com.huawei.hms.scankit.aiscan.common.z h() {
        return this.f44388d;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    C0588ha a(int i7, int i8, boolean z6) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.z zVar;
        com.huawei.hms.scankit.aiscan.common.z zVar2;
        com.huawei.hms.scankit.aiscan.common.z zVar3;
        com.huawei.hms.scankit.aiscan.common.z zVar4;
        com.huawei.hms.scankit.aiscan.common.z zVar5;
        int iC;
        com.huawei.hms.scankit.aiscan.common.z zVar6;
        com.huawei.hms.scankit.aiscan.common.z zVar7 = this.f44386b;
        com.huawei.hms.scankit.aiscan.common.z zVar8 = this.f44387c;
        com.huawei.hms.scankit.aiscan.common.z zVar9 = this.f44388d;
        com.huawei.hms.scankit.aiscan.common.z zVar10 = this.f44389e;
        if (i7 > 0) {
            com.huawei.hms.scankit.aiscan.common.z zVar11 = z6 ? zVar7 : zVar9;
            int iC2 = ((int) zVar11.c()) - i7;
            if (iC2 < 0) {
                iC2 = 0;
            }
            com.huawei.hms.scankit.aiscan.common.z zVar12 = new com.huawei.hms.scankit.aiscan.common.z(zVar11.b(), iC2);
            if (z6) {
                zVar = zVar12;
            } else {
                zVar2 = zVar12;
                zVar = zVar7;
            }
            if (i8 > 0) {
                if (z6) {
                    zVar5 = this.f44387c;
                } else {
                    zVar5 = this.f44389e;
                }
                iC = ((int) zVar5.c()) + i8;
                if (iC >= this.f44385a.b()) {
                    iC = this.f44385a.b() - 1;
                }
                zVar6 = new com.huawei.hms.scankit.aiscan.common.z(zVar5.b(), iC);
                if (z6) {
                    zVar3 = zVar6;
                } else {
                    zVar4 = zVar6;
                    zVar3 = zVar8;
                }
                return new C0588ha(this.f44385a, zVar, zVar3, zVar2, zVar4);
            }
            zVar3 = zVar8;
            zVar4 = zVar10;
            return new C0588ha(this.f44385a, zVar, zVar3, zVar2, zVar4);
        }
        zVar = zVar7;
        zVar2 = zVar9;
        if (i8 > 0) {
            if (z6) {
                zVar5 = this.f44387c;
            } else {
                zVar5 = this.f44389e;
            }
            iC = ((int) zVar5.c()) + i8;
            if (iC >= this.f44385a.b()) {
                iC = this.f44385a.b() - 1;
            }
            zVar6 = new com.huawei.hms.scankit.aiscan.common.z(zVar5.b(), iC);
            if (z6) {
                zVar3 = zVar6;
            } else {
                zVar4 = zVar6;
                zVar3 = zVar8;
            }
            return new C0588ha(this.f44385a, zVar, zVar3, zVar2, zVar4);
        }
        zVar3 = zVar8;
        zVar4 = zVar10;
        return new C0588ha(this.f44385a, zVar, zVar3, zVar2, zVar4);
    }

    com.huawei.hms.scankit.aiscan.common.z a() {
        return this.f44387c;
    }

    C0588ha(C0588ha c0588ha) {
        this.f44385a = c0588ha.f44385a;
        this.f44386b = c0588ha.g();
        this.f44387c = c0588ha.a();
        this.f44388d = c0588ha.h();
        this.f44389e = c0588ha.b();
        this.f44390f = c0588ha.e();
        this.f44391g = c0588ha.c();
        this.f44392h = c0588ha.f();
        this.f44393i = c0588ha.d();
    }
}
