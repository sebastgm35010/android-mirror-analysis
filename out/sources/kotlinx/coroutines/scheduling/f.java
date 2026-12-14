package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.p1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f extends p1 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f53185f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f53186g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final long f53187h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final String f53188i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private a f53189j0 = p();

    public f(int i7, int i8, long j7, String str) {
        this.f53185f0 = i7;
        this.f53186g0 = i8;
        this.f53187h0 = j7;
        this.f53188i0 = str;
    }

    private final a p() {
        return new a(this.f53185f0, this.f53186g0, this.f53187h0, this.f53188i0);
    }

    @Override // kotlinx.coroutines.j0
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        a.m(this.f53189j0, runnable, null, false, 6, null);
    }

    @Override // kotlinx.coroutines.j0
    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        a.m(this.f53189j0, runnable, null, true, 2, null);
    }

    public final void q(Runnable runnable, i iVar, boolean z6) {
        this.f53189j0.l(runnable, iVar, z6);
    }
}
