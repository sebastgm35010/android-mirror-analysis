package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0642v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.m f44588a;

    protected AbstractC0642v(com.huawei.hms.scankit.aiscan.common.m mVar) {
        this.f44588a = mVar;
    }

    public abstract AbstractC0642v a(com.huawei.hms.scankit.aiscan.common.m mVar);

    public abstract C0650x a(int i7, C0650x c0650x) throws C0546a;

    public abstract C0654y a() throws C0546a;

    public final int b() {
        return this.f44588a.a();
    }

    public final com.huawei.hms.scankit.aiscan.common.m c() {
        return this.f44588a;
    }

    public final int d() {
        return this.f44588a.c();
    }
}
