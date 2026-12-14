package d1;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g extends e {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected final kotlinx.coroutines.flow.e f47262h0;

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f47263b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        /* synthetic */ Object f47264f0;

        a(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = g.this.new a(continuation);
            aVar.f47264f0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f47263b;
            if (i7 == 0) {
                ResultKt.b(obj);
                kotlinx.coroutines.flow.f fVar = (kotlinx.coroutines.flow.f) this.f47264f0;
                g gVar = g.this;
                this.f47263b = 1;
                if (gVar.q(fVar, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.f fVar, Continuation continuation) {
            return ((a) create(fVar, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public g(kotlinx.coroutines.flow.e eVar, CoroutineContext coroutineContext, int i7, c1.e eVar2) {
        super(coroutineContext, i7, eVar2);
        this.f47262h0 = eVar;
    }

    static /* synthetic */ Object n(g gVar, kotlinx.coroutines.flow.f fVar, Continuation continuation) {
        if (gVar.f47253f0 == -3) {
            CoroutineContext f48961b = continuation.getF48726b();
            CoroutineContext coroutineContextPlus = f48961b.plus(gVar.f47252b);
            if (Intrinsics.e(coroutineContextPlus, f48961b)) {
                Object objQ = gVar.q(fVar, continuation);
                return objQ == kotlin.coroutines.intrinsics.a.c() ? objQ : Unit.f48771a;
            }
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.e(coroutineContextPlus.get(companion), f48961b.get(companion))) {
                Object objP = gVar.p(fVar, coroutineContextPlus, continuation);
                return objP == kotlin.coroutines.intrinsics.a.c() ? objP : Unit.f48771a;
            }
        }
        Object objCollect = super.collect(fVar, continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
    }

    static /* synthetic */ Object o(g gVar, c1.t tVar, Continuation continuation) {
        Object objQ = gVar.q(new x(tVar), continuation);
        return objQ == kotlin.coroutines.intrinsics.a.c() ? objQ : Unit.f48771a;
    }

    private final Object p(kotlinx.coroutines.flow.f fVar, CoroutineContext coroutineContext, Continuation continuation) {
        Object objC = f.c(coroutineContext, f.d(fVar, continuation.getF48726b()), null, new a(null), continuation, 4, null);
        return objC == kotlin.coroutines.intrinsics.a.c() ? objC : Unit.f48771a;
    }

    @Override // d1.e, kotlinx.coroutines.flow.e
    public Object collect(kotlinx.coroutines.flow.f fVar, Continuation continuation) {
        return n(this, fVar, continuation);
    }

    @Override // d1.e
    protected Object e(c1.t tVar, Continuation continuation) {
        return o(this, tVar, continuation);
    }

    protected abstract Object q(kotlinx.coroutines.flow.f fVar, Continuation continuation);

    @Override // d1.e
    public String toString() {
        return this.f47262h0 + " -> " + super.toString();
    }
}
