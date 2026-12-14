package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0625qb extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0628rb f44540a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0625qb(C0628rb c0628rb, String str) {
        super(str);
        this.f44540a = c0628rb;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f44540a.d();
    }
}
