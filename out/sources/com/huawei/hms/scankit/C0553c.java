package com.huawei.hms.scankit;

import android.os.RemoteException;
import com.huawei.hms.scankit.p.C0591i;

/* JADX INFO: renamed from: com.huawei.hms.scankit.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0553c implements C0591i.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0556f f43832a;

    C0553c(C0556f c0556f) {
        this.f43832a = c0556f;
    }

    @Override // com.huawei.hms.scankit.p.C0591i.c
    public void a() {
    }

    @Override // com.huawei.hms.scankit.p.C0591i.c
    public void b() {
        if (this.f43832a.G != null) {
            try {
                this.f43832a.G.onError(-1000);
            } catch (RemoteException unused) {
                com.huawei.hms.scankit.util.a.b(C0556f.f43871a, "RemoteException");
            }
        }
    }

    @Override // com.huawei.hms.scankit.p.C0591i.c
    public void onClosed() {
    }
}
