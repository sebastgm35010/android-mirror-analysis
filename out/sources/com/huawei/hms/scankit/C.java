package com.huawei.hms.scankit;

import com.huawei.hms.scankit.p.C0591i;

/* JADX INFO: loaded from: classes5.dex */
public class C implements C0591i.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f43589a;

    public C(n nVar) {
        this.f43589a = nVar;
    }

    @Override // com.huawei.hms.scankit.p.C0591i.d
    public void a(byte[] bArr) {
        com.huawei.hms.scankit.util.a.a("scan-time", "request frame time:" + System.currentTimeMillis());
        this.f43589a.a().obtainMessage(R.id.scankit_decode, bArr).sendToTarget();
    }
}
