package kotlinx.coroutines;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j1 extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53124b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f53125f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private kotlinx.coroutines.internal.a f53126g0;

    public static /* synthetic */ void A(j1 j1Var, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        j1Var.x(z6);
    }

    public static /* synthetic */ void q(j1 j1Var, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        j1Var.p(z6);
    }

    private final long s(boolean z6) {
        return z6 ? 4294967296L : 1L;
    }

    public final boolean B() {
        return this.f53124b >= s(true);
    }

    public final boolean C() {
        kotlinx.coroutines.internal.a aVar = this.f53126g0;
        if (aVar != null) {
            return aVar.c();
        }
        return true;
    }

    public abstract long D();

    public final boolean O() {
        a1 a1Var;
        kotlinx.coroutines.internal.a aVar = this.f53126g0;
        if (aVar == null || (a1Var = (a1) aVar.d()) == null) {
            return false;
        }
        a1Var.run();
        return true;
    }

    public boolean e0() {
        return false;
    }

    @Override // kotlinx.coroutines.j0
    public final j0 limitedParallelism(int i7) {
        kotlinx.coroutines.internal.j.a(i7);
        return this;
    }

    public final void p(boolean z6) {
        long jS = this.f53124b - s(z6);
        this.f53124b = jS;
        if (jS <= 0 && this.f53125f0) {
            shutdown();
        }
    }

    public abstract void shutdown();

    public final void t(a1 a1Var) {
        kotlinx.coroutines.internal.a aVar = this.f53126g0;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a();
            this.f53126g0 = aVar;
        }
        aVar.a(a1Var);
    }

    protected long w() {
        kotlinx.coroutines.internal.a aVar = this.f53126g0;
        return (aVar == null || aVar.c()) ? Long.MAX_VALUE : 0L;
    }

    public final void x(boolean z6) {
        this.f53124b += s(z6);
        if (z6) {
            return;
        }
        this.f53125f0 = true;
    }
}
