package kotlinx.coroutines.internal;

import com.mapbox.search.result.SearchAddress;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.a3;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends a1 implements CoroutineStackFrame, Continuation {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53078l0 = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation");

    @NotNull
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final kotlinx.coroutines.j0 f53079h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Continuation f53080i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Object f53081j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Object f53082k0;

    public f(kotlinx.coroutines.j0 j0Var, Continuation continuation) {
        super(-1);
        this.f53079h0 = j0Var;
        this.f53080i0 = continuation;
        this.f53081j0 = g.f53084a;
        this.f53082k0 = d0.b(getF48726b());
        this._reusableCancellableContinuation = null;
    }

    private final kotlinx.coroutines.q m() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof kotlinx.coroutines.q) {
            return (kotlinx.coroutines.q) obj;
        }
        return null;
    }

    @Override // kotlinx.coroutines.a1
    public void a(Object obj, Throwable th) {
        if (obj instanceof kotlinx.coroutines.e0) {
            ((kotlinx.coroutines.e0) obj).f52838b.invoke(th);
        }
    }

    @Override // kotlinx.coroutines.a1
    public Continuation c() {
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f53080i0;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext getF48726b() {
        return this.f53080i0.getF48726b();
    }

    @Override // kotlinx.coroutines.a1
    public Object i() {
        Object obj = this.f53081j0;
        this.f53081j0 = g.f53084a;
        return obj;
    }

    public final void j() {
        while (this._reusableCancellableContinuation == g.f53085b) {
        }
    }

    public final kotlinx.coroutines.q k() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = g.f53085b;
                return null;
            }
            if (obj instanceof kotlinx.coroutines.q) {
                if (androidx.concurrent.futures.a.a(f53078l0, this, obj, g.f53085b)) {
                    return (kotlinx.coroutines.q) obj;
                }
            } else if (obj != g.f53085b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void l(CoroutineContext coroutineContext, Object obj) {
        this.f53081j0 = obj;
        this.f52806g0 = 1;
        this.f53079h0.dispatchYield(coroutineContext, this);
    }

    public final boolean n() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean o(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            z zVar = g.f53085b;
            if (Intrinsics.e(obj, zVar)) {
                if (androidx.concurrent.futures.a.a(f53078l0, this, zVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.a.a(f53078l0, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void p() {
        j();
        kotlinx.coroutines.q qVarM = m();
        if (qVarM != null) {
            qVarM.o();
        }
    }

    public final Throwable q(kotlinx.coroutines.p pVar) {
        z zVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            zVar = g.f53085b;
            if (obj != zVar) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.a.a(f53078l0, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(f53078l0, this, zVar, pVar));
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        CoroutineContext context = this.f53080i0.getF48726b();
        Object objD = kotlinx.coroutines.h0.d(obj, null, 1, null);
        if (this.f53079h0.isDispatchNeeded(context)) {
            this.f53081j0 = objD;
            this.f52806g0 = 0;
            this.f53079h0.dispatch(context, this);
            return;
        }
        j1 j1VarB = a3.f52808a.b();
        if (j1VarB.B()) {
            this.f53081j0 = objD;
            this.f52806g0 = 0;
            j1VarB.t(this);
            return;
        }
        j1VarB.x(true);
        try {
            CoroutineContext context2 = getF48726b();
            Object objC = d0.c(context2, this.f53082k0);
            try {
                this.f53080i0.resumeWith(obj);
                Unit unit = Unit.f48771a;
                d0.a(context2, objC);
                while (j1VarB.O()) {
                }
            } catch (Throwable th) {
                d0.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h(th2, null);
            } finally {
                j1VarB.p(true);
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f53079h0 + SearchAddress.SEPARATOR + r0.c(this.f53080i0) + ']';
    }
}
