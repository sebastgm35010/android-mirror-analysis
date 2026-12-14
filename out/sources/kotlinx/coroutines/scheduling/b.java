package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.p1;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends p1 implements Executor {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final b f53181f0 = new b();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final j0 f53182g0 = m.f53201b.limitedParallelism(c0.d("kotlinx.coroutines.io.parallelism", kotlin.ranges.d.f(64, a0.a()), 0, 0, 12, null));

    private b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // kotlinx.coroutines.j0
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        f53182g0.dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.j0
    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        f53182g0.dispatchYield(coroutineContext, runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        dispatch(EmptyCoroutineContext.f48964b, runnable);
    }

    @Override // kotlinx.coroutines.j0
    public j0 limitedParallelism(int i7) {
        return m.f53201b.limitedParallelism(i7);
    }

    @Override // kotlinx.coroutines.j0
    public String toString() {
        return "Dispatchers.IO";
    }
}
