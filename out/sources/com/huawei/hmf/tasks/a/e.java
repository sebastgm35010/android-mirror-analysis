package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes5.dex */
final class e<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43037a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i<Void> f43039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f43040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f43041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f43042f;

    e(int i7, i<Void> iVar) {
        this.f43038b = i7;
        this.f43039c = iVar;
    }

    private void a() {
        if (this.f43040d >= this.f43038b) {
            if (this.f43041e != null) {
                this.f43039c.a(new ExecutionException("a task failed", this.f43041e));
            } else if (this.f43042f) {
                this.f43039c.a();
            } else {
                this.f43039c.a((Void) null);
            }
        }
    }

    @Override // com.huawei.hmf.tasks.OnCanceledListener
    public final void onCanceled() {
        synchronized (this.f43037a) {
            this.f43040d++;
            this.f43042f = true;
            a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.f43037a) {
            this.f43040d++;
            this.f43041e = exc;
            a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnSuccessListener
    public final void onSuccess(TResult tresult) {
        synchronized (this.f43037a) {
            this.f43040d++;
            a();
        }
    }
}
