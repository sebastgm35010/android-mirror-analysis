package d1;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.d2;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends ContinuationImpl implements kotlinx.coroutines.flow.f, CoroutineStackFrame {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.flow.f f47317b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CoroutineContext f47318f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f47319g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private CoroutineContext f47320h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Continuation f47321i0;

    static final class a extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f47322b = new a();

        a() {
            super(2);
        }

        public final Integer a(int i7, CoroutineContext.Element element) {
            return Integer.valueOf(i7 + 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (CoroutineContext.Element) obj2);
        }
    }

    public u(kotlinx.coroutines.flow.f fVar, CoroutineContext coroutineContext) {
        super(r.f47311b, EmptyCoroutineContext.f48964b);
        this.f47317b = fVar;
        this.f47318f0 = coroutineContext;
        this.f47319g0 = ((Number) coroutineContext.fold(0, a.f47322b)).intValue();
    }

    private final void c(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Object obj) {
        if (coroutineContext2 instanceof m) {
            l((m) coroutineContext2, obj);
        }
        w.a(this, coroutineContext);
    }

    private final Object d(Continuation continuation, Object obj) {
        CoroutineContext context = continuation.getF48726b();
        d2.i(context);
        CoroutineContext coroutineContext = this.f47320h0;
        if (coroutineContext != context) {
            c(context, coroutineContext, obj);
            this.f47320h0 = context;
        }
        this.f47321i0 = continuation;
        Object objInvoke = v.f47323a.invoke(this.f47317b, obj, this);
        if (!Intrinsics.e(objInvoke, kotlin.coroutines.intrinsics.a.c())) {
            this.f47321i0 = null;
        }
        return objInvoke;
    }

    private final void l(m mVar, Object obj) {
        throw new IllegalStateException(kotlin.text.f.f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + mVar.f47309b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlinx.coroutines.flow.f
    public Object emit(Object obj, Continuation continuation) {
        try {
            Object objD = d(continuation, obj);
            if (objD == kotlin.coroutines.intrinsics.a.c()) {
                DebugProbesKt.c(continuation);
            }
            return objD == kotlin.coroutines.intrinsics.a.c() ? objD : Unit.f48771a;
        } catch (Throwable th) {
            this.f47320h0 = new m(th, continuation.getF48726b());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f47321i0;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext getF48726b() {
        CoroutineContext coroutineContext = this.f47320h0;
        return coroutineContext == null ? EmptyCoroutineContext.f48964b : coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object invokeSuspend(Object obj) {
        Throwable thD = Result.d(obj);
        if (thD != null) {
            this.f47320h0 = new m(thD, getF48726b());
        }
        Continuation continuation = this.f47321i0;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return kotlin.coroutines.intrinsics.a.c();
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
