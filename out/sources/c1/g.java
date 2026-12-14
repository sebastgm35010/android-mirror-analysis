package c1;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.h2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g extends kotlinx.coroutines.a implements f {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final f f1793g0;

    public g(CoroutineContext coroutineContext, f fVar, boolean z6, boolean z7) {
        super(coroutineContext, z6, z7);
        this.f1793g0 = fVar;
    }

    @Override // c1.v
    public Object C(Continuation continuation) {
        return this.f1793g0.C(continuation);
    }

    @Override // c1.z
    public boolean D(Throwable th) {
        return this.f1793g0.D(th);
    }

    @Override // c1.z
    public Object E(Object obj, Continuation continuation) {
        return this.f1793g0.E(obj, continuation);
    }

    @Override // kotlinx.coroutines.h2
    public void P(Throwable th) {
        CancellationException cancellationExceptionF0 = h2.F0(this, th, null, 1, null);
        this.f1793g0.a(cancellationExceptionF0);
        N(cancellationExceptionF0);
    }

    protected final f R0() {
        return this.f1793g0;
    }

    @Override // kotlinx.coroutines.h2, kotlinx.coroutines.z1, c1.v
    public final void a(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new a2(S(), null, this);
        }
        P(cancellationException);
    }

    @Override // c1.z
    public void g(Function1 function1) {
        this.f1793g0.g(function1);
    }

    @Override // c1.v
    public h iterator() {
        return this.f1793g0.iterator();
    }

    @Override // c1.z
    public Object m(Object obj) {
        return this.f1793g0.m(obj);
    }

    @Override // c1.v
    public Object o() {
        return this.f1793g0.o();
    }

    @Override // c1.v
    public Object p(Continuation continuation) {
        Object objP = this.f1793g0.p(continuation);
        kotlin.coroutines.intrinsics.a.c();
        return objP;
    }

    @Override // c1.z
    public boolean q() {
        return this.f1793g0.q();
    }

    public final f Q0() {
        return this;
    }
}
