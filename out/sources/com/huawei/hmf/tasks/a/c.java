package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.CancellationToken;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends CancellationToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Runnable> f43029a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f43030b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f43031c = false;

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final boolean isCancellationRequested() {
        return this.f43031c;
    }

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final CancellationToken register(Runnable runnable) {
        synchronized (this.f43030b) {
            try {
                if (this.f43031c) {
                    runnable.run();
                } else {
                    this.f43029a.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }
}
