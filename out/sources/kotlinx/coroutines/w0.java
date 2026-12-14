package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public interface w0 {

    public static final class a {
        public static f1 a(w0 w0Var, long j7, Runnable runnable, CoroutineContext coroutineContext) {
            return t0.a().m(j7, runnable, coroutineContext);
        }
    }

    void k(long j7, p pVar);

    f1 m(long j7, Runnable runnable, CoroutineContext coroutineContext);
}
