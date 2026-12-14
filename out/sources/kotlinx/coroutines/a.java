package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends h2 implements z1, Continuation, n0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final CoroutineContext f52805f0;

    public a(CoroutineContext coroutineContext, boolean z6, boolean z7) {
        super(z7);
        if (z6) {
            j0((z1) coroutineContext.get(z1.f53241e0));
        }
        this.f52805f0 = coroutineContext.plus(this);
    }

    protected void M0(Object obj) {
        K(obj);
    }

    protected void N0(Throwable th, boolean z6) {
    }

    protected void O0(Object obj) {
    }

    public final void P0(p0 p0Var, Object obj, Function2 function2) {
        p0Var.g(function2, obj, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.h2
    public String S() {
        return r0.a(this) + " was cancelled";
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public final CoroutineContext getF48961b() {
        return this.f52805f0;
    }

    @Override // kotlinx.coroutines.n0
    public CoroutineContext getCoroutineContext() {
        return this.f52805f0;
    }

    @Override // kotlinx.coroutines.h2
    public final void i0(Throwable th) {
        m0.a(this.f52805f0, th);
    }

    @Override // kotlinx.coroutines.h2, kotlinx.coroutines.z1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.h2
    public String r0() {
        String strB = i0.b(this.f52805f0);
        if (strB == null) {
            return super.r0();
        }
        return '\"' + strB + "\":" + super.r0();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object objP0 = p0(h0.d(obj, null, 1, null));
        if (objP0 == i2.f53053b) {
            return;
        }
        M0(objP0);
    }

    @Override // kotlinx.coroutines.h2
    protected final void w0(Object obj) {
        if (!(obj instanceof d0)) {
            O0(obj);
        } else {
            d0 d0Var = (d0) obj;
            N0(d0Var.f52820a, d0Var.a());
        }
    }
}
