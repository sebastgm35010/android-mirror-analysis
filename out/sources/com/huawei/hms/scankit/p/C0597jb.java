package com.huawei.hms.scankit.p;

import java.util.TimerTask;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C0597jb extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0593ib.b f44467a;

    C0597jb(C0593ib.b bVar) {
        this.f44467a = bVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            this.f44467a.f44440c = true;
            this.f44467a.b();
        } catch (Exception unused) {
            com.huawei.hms.scankit.util.a.b(this.f44467a.f44438a, "onLog Exception");
        }
    }
}
