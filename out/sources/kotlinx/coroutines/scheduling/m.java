package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes7.dex */
final class m extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f53201b = new m();

    private m() {
    }

    @Override // kotlinx.coroutines.j0
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        c.f53183k0.q(runnable, l.f53200g, false);
    }

    @Override // kotlinx.coroutines.j0
    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        c.f53183k0.q(runnable, l.f53200g, true);
    }
}
