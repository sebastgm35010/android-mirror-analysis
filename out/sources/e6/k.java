package e6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {
    private final Executor mExecutor;

    public k(Executor executor) {
        if (executor == null) {
            throw new IllegalStateException("Executor must not be null");
        }
        this.mExecutor = executor;
    }

    public Executor getExecutor() {
        return this.mExecutor;
    }
}
