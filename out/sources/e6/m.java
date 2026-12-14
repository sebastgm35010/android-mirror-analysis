package e6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m {

    public static abstract class a {
        private final Executor mExecutor;

        public a(Executor executor) {
            if (executor == null) {
                throw new IllegalStateException("Executor must not be null");
            }
            this.mExecutor = executor;
        }

        public Executor getExecutor() {
            return this.mExecutor;
        }
    }
}
