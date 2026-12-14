package io.grpc.internal;

import io.grpc.Context;

/* JADX INFO: loaded from: classes7.dex */
abstract class ContextRunnable implements Runnable {
    private final Context context;

    protected ContextRunnable(Context context) {
        this.context = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context contextAttach = this.context.attach();
        try {
            runInContext();
        } finally {
            this.context.detach(contextAttach);
        }
    }

    public abstract void runInContext();
}
