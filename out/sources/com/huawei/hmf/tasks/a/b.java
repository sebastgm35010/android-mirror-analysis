package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class b<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OnCanceledListener f43025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f43026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f43027c = new Object();

    b(Executor executor, OnCanceledListener onCanceledListener) {
        this.f43025a = onCanceledListener;
        this.f43026b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f43027c) {
            this.f43025a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(Task<TResult> task) {
        if (task.isCanceled()) {
            this.f43026b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (b.this.f43027c) {
                        try {
                            if (b.this.f43025a != null) {
                                b.this.f43025a.onCanceled();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }
}
