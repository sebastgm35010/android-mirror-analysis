package kotlinx.coroutines.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
public class x extends kotlinx.coroutines.a implements CoroutineStackFrame {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Continuation f53119g0;

    public x(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, true, true);
        this.f53119g0 = continuation;
    }

    @Override // kotlinx.coroutines.h2
    protected void K(Object obj) {
        g.c(IntrinsicsKt__IntrinsicsJvmKt.b(this.f53119g0), kotlinx.coroutines.h0.a(obj, this.f53119g0), null, 2, null);
    }

    @Override // kotlinx.coroutines.a
    protected void M0(Object obj) {
        Continuation continuation = this.f53119g0;
        continuation.resumeWith(kotlinx.coroutines.h0.a(obj, continuation));
    }

    public final z1 Q0() {
        kotlinx.coroutines.v vVarF0 = f0();
        if (vVarF0 != null) {
            return vVarF0.getParent();
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f53119g0;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlinx.coroutines.h2
    protected final boolean k0() {
        return true;
    }
}
