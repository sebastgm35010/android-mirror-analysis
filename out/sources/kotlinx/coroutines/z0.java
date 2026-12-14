package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 extends kotlinx.coroutines.internal.x {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53240h0 = AtomicIntegerFieldUpdater.newUpdater(z0.class, "_decision");

    @NotNull
    private volatile /* synthetic */ int _decision;

    public z0(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, continuation);
        this._decision = 0;
    }

    private final boolean S0() {
        do {
            int i7 = this._decision;
            if (i7 != 0) {
                if (i7 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f53240h0.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean T0() {
        do {
            int i7 = this._decision;
            if (i7 != 0) {
                if (i7 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f53240h0.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // kotlinx.coroutines.internal.x, kotlinx.coroutines.h2
    protected void K(Object obj) {
        M0(obj);
    }

    @Override // kotlinx.coroutines.internal.x, kotlinx.coroutines.a
    protected void M0(Object obj) {
        if (S0()) {
            return;
        }
        kotlinx.coroutines.internal.g.c(IntrinsicsKt__IntrinsicsJvmKt.b(this.f53119g0), h0.a(obj, this.f53119g0), null, 2, null);
    }

    public final Object R0() {
        if (T0()) {
            return kotlin.coroutines.intrinsics.a.c();
        }
        Object objH = i2.h(g0());
        if (objH instanceof d0) {
            throw ((d0) objH).f52820a;
        }
        return objH;
    }
}
