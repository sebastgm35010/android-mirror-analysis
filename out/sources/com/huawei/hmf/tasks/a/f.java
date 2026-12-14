package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class f<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OnFailureListener f43043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f43044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f43045c = new Object();

    f(Executor executor, OnFailureListener onFailureListener) {
        this.f43043a = onFailureListener;
        this.f43044b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f43045c) {
            this.f43043a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        this.f43044b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.f.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (f.this.f43045c) {
                    try {
                        if (f.this.f43043a != null) {
                            f.this.f43043a.onFailure(task.getException());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }
}
