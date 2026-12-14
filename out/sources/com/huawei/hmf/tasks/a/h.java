package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class h<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OnSuccessListener<TResult> f43050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f43051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f43052c = new Object();

    h(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        this.f43050a = onSuccessListener;
        this.f43051b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f43052c) {
            this.f43050a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        if (!task.isSuccessful() || task.isCanceled()) {
            return;
        }
        this.f43051b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.h.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (h.this.f43052c) {
                    try {
                        if (h.this.f43050a != null) {
                            h.this.f43050a.onSuccess(task.getResult());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }
}
