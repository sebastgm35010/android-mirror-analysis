package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class q extends a1 implements p, CoroutineStackFrame {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53148k0 = AtomicIntegerFieldUpdater.newUpdater(q.class, "_decision");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53149l0 = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_state");

    @NotNull
    private volatile /* synthetic */ int _decision;

    @NotNull
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Continuation f53150h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final CoroutineContext f53151i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private f1 f53152j0;

    public q(Continuation continuation, int i7) {
        super(i7);
        this.f53150h0 = continuation;
        this.f53151i0 = continuation.getF48726b();
        this._decision = 0;
        this._state = d.f52818b;
    }

    private final f1 C() {
        z1 z1Var = (z1) getF48726b().get(z1.f53241e0);
        if (z1Var == null) {
            return null;
        }
        f1 f1VarD = z1.a.d(z1Var, true, false, new u(this), 2, null);
        this.f53152j0 = f1VarD;
        return f1VarD;
    }

    private final boolean D() {
        return b1.c(this.f52806g0) && ((kotlinx.coroutines.internal.f) this.f53150h0).n();
    }

    private final n E(Function1 function1) {
        return function1 instanceof n ? (n) function1 : new w1(function1);
    }

    private final void F(Function1 function1, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + function1 + ", already has " + obj).toString());
    }

    private final void I() {
        Throwable thQ;
        Continuation continuation = this.f53150h0;
        kotlinx.coroutines.internal.f fVar = continuation instanceof kotlinx.coroutines.internal.f ? (kotlinx.coroutines.internal.f) continuation : null;
        if (fVar == null || (thQ = fVar.q(this)) == null) {
            return;
        }
        o();
        e(thQ);
    }

    private final void K(Object obj, int i7, Function1 function1) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof p2)) {
                if (obj2 instanceof t) {
                    t tVar = (t) obj2;
                    if (tVar.c()) {
                        if (function1 != null) {
                            m(function1, tVar.f52820a);
                            return;
                        }
                        return;
                    }
                }
                j(obj);
                throw new KotlinNothingValueException();
            }
        } while (!androidx.concurrent.futures.a.a(f53149l0, this, obj2, M((p2) obj2, obj, i7, function1, null)));
        p();
        q(i7);
    }

    static /* synthetic */ void L(q qVar, Object obj, int i7, Function1 function1, int i8, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i8 & 4) != 0) {
            function1 = null;
        }
        qVar.K(obj, i7, function1);
    }

    private final Object M(p2 p2Var, Object obj, int i7, Function1 function1, Object obj2) {
        if (obj instanceof d0) {
            return obj;
        }
        if (!b1.b(i7) && obj2 == null) {
            return obj;
        }
        if (function1 != null || (((p2Var instanceof n) && !(p2Var instanceof g)) || obj2 != null)) {
            return new c0(obj, p2Var instanceof n ? (n) p2Var : null, function1, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean N() {
        do {
            int i7 = this._decision;
            if (i7 != 0) {
                if (i7 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f53148k0.compareAndSet(this, 0, 2));
        return true;
    }

    private final kotlinx.coroutines.internal.z O(Object obj, Object obj2, Function1 function1) {
        Object obj3;
        do {
            obj3 = this._state;
            if (!(obj3 instanceof p2)) {
                if ((obj3 instanceof c0) && obj2 != null && ((c0) obj3).f52814d == obj2) {
                    return r.f53154a;
                }
                return null;
            }
        } while (!androidx.concurrent.futures.a.a(f53149l0, this, obj3, M((p2) obj3, obj, this.f52806g0, function1, obj2)));
        p();
        return r.f53154a;
    }

    private final boolean P() {
        do {
            int i7 = this._decision;
            if (i7 != 0) {
                if (i7 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f53148k0.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void j(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void k(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            m0.a(getF48726b(), new g0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean n(Throwable th) {
        if (D()) {
            return ((kotlinx.coroutines.internal.f) this.f53150h0).o(th);
        }
        return false;
    }

    private final void p() {
        if (D()) {
            return;
        }
        o();
    }

    private final void q(int i7) {
        if (N()) {
            return;
        }
        b1.a(this, i7);
    }

    private final String y() {
        Object objV = v();
        if (objV instanceof p2) {
            return "Active";
        }
        return objV instanceof t ? "Cancelled" : "Completed";
    }

    @Override // kotlinx.coroutines.p
    public Object A(Object obj, Object obj2, Function1 function1) {
        return O(obj, obj2, function1);
    }

    @Override // kotlinx.coroutines.p
    public void B(j0 j0Var, Object obj) {
        Continuation continuation = this.f53150h0;
        kotlinx.coroutines.internal.f fVar = continuation instanceof kotlinx.coroutines.internal.f ? (kotlinx.coroutines.internal.f) continuation : null;
        L(this, obj, (fVar != null ? fVar.f53079h0 : null) == j0Var ? 4 : this.f52806g0, null, 4, null);
    }

    protected String G() {
        return "CancellableContinuation";
    }

    public final void H(Throwable th) {
        if (n(th)) {
            return;
        }
        e(th);
        p();
    }

    public final boolean J() {
        Object obj = this._state;
        if ((obj instanceof c0) && ((c0) obj).f52814d != null) {
            o();
            return false;
        }
        this._decision = 0;
        this._state = d.f52818b;
        return true;
    }

    @Override // kotlinx.coroutines.a1
    public void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof p2) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof d0) {
                return;
            }
            if (obj2 instanceof c0) {
                c0 c0Var = (c0) obj2;
                if (!(!c0Var.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (androidx.concurrent.futures.a.a(f53149l0, this, obj2, c0.b(c0Var, null, null, null, null, th, 15, null))) {
                    c0Var.d(this, th);
                    return;
                }
            } else if (androidx.concurrent.futures.a.a(f53149l0, this, obj2, new c0(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.p
    public void b(Object obj, Function1 function1) {
        K(obj, this.f52806g0, function1);
    }

    @Override // kotlinx.coroutines.a1
    public final Continuation c() {
        return this.f53150h0;
    }

    @Override // kotlinx.coroutines.a1
    public Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // kotlinx.coroutines.p
    public boolean e(Throwable th) {
        Object obj;
        boolean z6;
        do {
            obj = this._state;
            if (!(obj instanceof p2)) {
                return false;
            }
            z6 = obj instanceof n;
        } while (!androidx.concurrent.futures.a.a(f53149l0, this, obj, new t(this, th, z6)));
        n nVar = z6 ? (n) obj : null;
        if (nVar != null) {
            l(nVar, th);
        }
        p();
        q(this.f52806g0);
        return true;
    }

    @Override // kotlinx.coroutines.a1
    public Object g(Object obj) {
        return obj instanceof c0 ? ((c0) obj).f52811a : obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f53150h0;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext getF48726b() {
        return this.f53151i0;
    }

    @Override // kotlinx.coroutines.a1
    public Object i() {
        return v();
    }

    @Override // kotlinx.coroutines.p
    public boolean isActive() {
        return v() instanceof p2;
    }

    @Override // kotlinx.coroutines.p
    public boolean isCancelled() {
        return v() instanceof t;
    }

    @Override // kotlinx.coroutines.p
    public boolean isCompleted() {
        return !(v() instanceof p2);
    }

    public final void l(n nVar, Throwable th) {
        try {
            nVar.a(th);
        } catch (Throwable th2) {
            m0.a(getF48726b(), new g0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            m0.a(getF48726b(), new g0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void o() {
        f1 f1Var = this.f53152j0;
        if (f1Var == null) {
            return;
        }
        f1Var.dispose();
        this.f53152j0 = o2.f53144b;
    }

    public Throwable r(z1 z1Var) {
        return z1Var.v();
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        L(this, h0.c(obj, this), this.f52806g0, null, 4, null);
    }

    @Override // kotlinx.coroutines.p
    public void s(Object obj) {
        q(this.f52806g0);
    }

    @Override // kotlinx.coroutines.p
    public Object t(Object obj, Object obj2) {
        return O(obj, obj2, null);
    }

    public String toString() {
        return G() + '(' + r0.c(this.f53150h0) + "){" + y() + "}@" + r0.b(this);
    }

    public final Object u() {
        z1 z1Var;
        boolean zD = D();
        if (P()) {
            if (this.f53152j0 == null) {
                C();
            }
            if (zD) {
                I();
            }
            return kotlin.coroutines.intrinsics.a.c();
        }
        if (zD) {
            I();
        }
        Object objV = v();
        if (objV instanceof d0) {
            throw ((d0) objV).f52820a;
        }
        if (!b1.b(this.f52806g0) || (z1Var = (z1) getF48726b().get(z1.f53241e0)) == null || z1Var.isActive()) {
            return g(objV);
        }
        CancellationException cancellationExceptionV = z1Var.v();
        a(objV, cancellationExceptionV);
        throw cancellationExceptionV;
    }

    public final Object v() {
        return this._state;
    }

    @Override // kotlinx.coroutines.p
    public void w(Function1 function1) {
        n nVarE = E(function1);
        while (true) {
            Object obj = this._state;
            if (obj instanceof d) {
                if (androidx.concurrent.futures.a.a(f53149l0, this, obj, nVarE)) {
                    return;
                }
            } else if (obj instanceof n) {
                F(function1, obj);
            } else {
                boolean z6 = obj instanceof d0;
                if (z6) {
                    d0 d0Var = (d0) obj;
                    if (!d0Var.b()) {
                        F(function1, obj);
                    }
                    if (obj instanceof t) {
                        if (!z6) {
                            d0Var = null;
                        }
                        k(function1, d0Var != null ? d0Var.f52820a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof c0) {
                    c0 c0Var = (c0) obj;
                    if (c0Var.f52812b != null) {
                        F(function1, obj);
                    }
                    if (nVarE instanceof g) {
                        return;
                    }
                    if (c0Var.c()) {
                        k(function1, c0Var.f52815e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.a.a(f53149l0, this, obj, c0.b(c0Var, null, nVarE, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (nVarE instanceof g) {
                        return;
                    }
                    if (androidx.concurrent.futures.a.a(f53149l0, this, obj, new c0(obj, nVarE, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // kotlinx.coroutines.p
    public Object x(Throwable th) {
        return O(new d0(th, false, 2, null), null, null);
    }

    public void z() {
        f1 f1VarC = C();
        if (f1VarC != null && isCompleted()) {
            f1VarC.dispose();
            this.f53152j0 = o2.f53144b;
        }
    }
}
