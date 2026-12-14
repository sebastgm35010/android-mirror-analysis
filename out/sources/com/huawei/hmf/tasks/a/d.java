package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class d<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Executor f43032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OnCompleteListener<TResult> f43033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f43034c = new Object();

    d(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.f43033b = onCompleteListener;
        this.f43032a = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f43034c) {
            this.f43033b = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        this.f43032a.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.d.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (d.this.f43034c) {
                    try {
                        if (d.this.f43033b != null) {
                            d.this.f43033b.onComplete(task);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }
}
